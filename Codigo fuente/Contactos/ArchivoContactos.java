package Contactos;

//Importamos las clases necesarias para el manejo del archivo de texto.
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Vector;

//Creación de la clase ArchivoContactos (realiza las operaciones CRUD sobre el archivo de texto de contactos).
public class ArchivoContactos {

    //Sección para declaración de atributos.
    String NombreArchivo; //Ruta del archivo de texto donde se guardan los contactos.

    //Creamos el constructor que recibe la ruta del archivo de texto.
    public ArchivoContactos(String NombreArchivo){

        //Asignamos el valor recibido al atributo.
        this.NombreArchivo = NombreArchivo;
    }

    //Creamos un método get para el nombre del archivo.
    public String GetNombreArchivo(){

        //Retornamos el nombre del archivo.
        return NombreArchivo;
    }

    //Creamos un método set para el nombre del archivo.
    public void SetNombreArchivo(String NombreArchivo){

        //Asignamos el nuevo nombre del archivo.
        this.NombreArchivo = NombreArchivo;
    }

    //Creamos un método que lee una línea del archivo y la convierte a UTF-8 (para que se lean bien las tildes y la ñ).
    private String LeerLinea(RandomAccessFile Archivo) throws IOException {

        //RandomAccessFile lee cada byte como un carácter, por eso se vuelve a armar el texto en UTF-8.
        String Linea = Archivo.readLine();
        if (Linea == null){
            return null;
        }
        return new String(Linea.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
    }

    //Creamos un método que escribe una línea en el archivo en UTF-8, seguida de un salto de línea.
    private void EscribirLinea(RandomAccessFile Archivo, String Linea) throws IOException {

        //Escribimos los bytes de la línea en UTF-8 y el separador de línea del sistema.
        Archivo.write(Linea.getBytes(StandardCharsets.UTF_8));
        Archivo.write(System.lineSeparator().getBytes(StandardCharsets.UTF_8));
    }

    //Creamos un método que lee todos los contactos del archivo (operación Read).
    public Vector<Contacto> Leer() throws IOException {

        //Creamos el vector de contactos; si el archivo no existe se crea vacío.
        Vector<Contacto> Contactos = new Vector<Contacto>();
        File MiArchivo = new File(NombreArchivo);
        if (!MiArchivo.exists()){
            MiArchivo.createNewFile();
        }

        //Abrimos el archivo en modo lectura y escritura, y leemos línea por línea mientras no se llegue al final.
        RandomAccessFile Archivo = new RandomAccessFile(MiArchivo, "rw");
        while (Archivo.getFilePointer() < Archivo.length()){
            String Linea = LeerLinea(Archivo);

            //Las líneas vacías se ignoran.
            if (!Linea.trim().isEmpty()){
                Contactos.add(Contacto.DesdeLinea(Linea));
            }
        }

        //Cerramos el archivo y retornamos los contactos.
        Archivo.close();
        return Contactos;
    }

    //Creamos un método que busca un contacto por su nombre (sin importar mayúsculas y minúsculas).
    public Contacto Buscar(String Nombre) throws IOException {

        //Recorremos los contactos; si el nombre coincide se retorna el contacto.
        Vector<Contacto> Contactos = Leer();
        for (int i = 0; i < Contactos.size(); i++){
            if (Contactos.elementAt(i).GetNombre().equalsIgnoreCase(Nombre)){
                return Contactos.elementAt(i);
            }
        }

        //Si no se encuentra se retorna null.
        return null;
    }

    //Creamos un método que agrega un contacto al final del archivo (operación Create).
    public void Crear(Contacto NuevoContacto) throws Exception {

        //Revisamos que no exista otro contacto con el mismo nombre o el mismo número.
        Vector<Contacto> Contactos = Leer();
        for (int i = 0; i < Contactos.size(); i++){
            Contacto MiContacto = Contactos.elementAt(i);
            if (MiContacto.GetNombre().equalsIgnoreCase(NuevoContacto.GetNombre()) || MiContacto.GetNumero() == NuevoContacto.GetNumero()){
                throw new Exception("El contacto ya existe: " + MiContacto.GetNombre() + " - " + MiContacto.GetNumero());
            }
        }

        //Abrimos el archivo, nos ubicamos al final y escribimos la línea del nuevo contacto.
        RandomAccessFile Archivo = new RandomAccessFile(NombreArchivo, "rw");
        Archivo.seek(Archivo.length());
        EscribirLinea(Archivo, NuevoContacto.ConvertirLinea());
        Archivo.close();
    }

    //Creamos un método que actualiza el número de un contacto (operación Update).
    public void Actualizar(String Nombre, long NuevoNumero) throws Exception {

        //Revisamos que el contacto exista.
        Vector<Contacto> Contactos = Leer();
        Contacto Encontrado = null;
        for (int i = 0; i < Contactos.size(); i++){
            if (Contactos.elementAt(i).GetNombre().equalsIgnoreCase(Nombre)){
                Encontrado = Contactos.elementAt(i);
            } else if (Contactos.elementAt(i).GetNumero() == NuevoNumero){
                //El nuevo número no puede ser el de otro contacto.
                throw new Exception("El número " + NuevoNumero + " ya pertenece a " + Contactos.elementAt(i).GetNombre());
            }
        }
        if (Encontrado == null){
            throw new Exception("No existe un contacto con el nombre " + Nombre);
        }

        //Cambiamos el número y reescribimos el archivo con todos los contactos.
        Encontrado.SetNumero(NuevoNumero);
        Reescribir(Contactos);
    }

    //Creamos un método que elimina un contacto del archivo (operación Delete).
    public void Eliminar(String Nombre) throws Exception {

        //Buscamos el contacto y lo quitamos del vector.
        Vector<Contacto> Contactos = Leer();
        boolean Eliminado = false;
        for (int i = 0; i < Contactos.size(); i++){
            if (Contactos.elementAt(i).GetNombre().equalsIgnoreCase(Nombre)){
                Contactos.removeElementAt(i);
                Eliminado = true;
                break;
            }
        }
        if (!Eliminado){
            throw new Exception("No existe un contacto con el nombre " + Nombre);
        }

        //Reescribimos el archivo sin el contacto eliminado.
        Reescribir(Contactos);
    }

    //Creamos un método que reescribe el archivo usando un archivo temporal, como en el material guía.
    private void Reescribir(Vector<Contacto> Contactos) throws IOException {

        //Escribimos todos los contactos en un archivo temporal.
        File Temporal = new File(NombreArchivo + ".tmp");
        RandomAccessFile ArchivoTemporal = new RandomAccessFile(Temporal, "rw");
        ArchivoTemporal.setLength(0);
        for (int i = 0; i < Contactos.size(); i++){
            EscribirLinea(ArchivoTemporal, Contactos.elementAt(i).ConvertirLinea());
        }

        //Copiamos el contenido del temporal al archivo original (dejándolo del mismo tamaño) y borramos el temporal.
        RandomAccessFile Archivo = new RandomAccessFile(NombreArchivo, "rw");
        ArchivoTemporal.seek(0);
        byte[] Contenido = new byte[(int) ArchivoTemporal.length()];
        ArchivoTemporal.readFully(Contenido);
        Archivo.setLength(0);
        Archivo.write(Contenido);
        Archivo.close();
        ArchivoTemporal.close();
        Temporal.delete();
    }
}
