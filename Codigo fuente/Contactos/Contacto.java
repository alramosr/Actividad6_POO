package Contactos;

//Creación de la clase Contacto (contacto de un amigo con su nombre y su número de teléfono).
public class Contacto {

    //Sección para declaración de atributos.
    String Nombre;
    long Numero; //Número de teléfono (long porque un celular de 10 dígitos no cabe en un int).

    //Creamos el constructor que inicializa el nombre y el número del contacto.
    public Contacto(String Nombre, long Numero){

        //Asignamos los valores recibidos a los atributos.
        this.Nombre = Nombre;
        this.Numero = Numero;
    }

    //Creamos un método get para el nombre.
    public String GetNombre(){

        //Retornamos el nombre.
        return Nombre;
    }

    //Creamos un método get para el número.
    public long GetNumero(){

        //Retornamos el número.
        return Numero;
    }

    //Creamos un método set para el nombre.
    public void SetNombre(String Nombre){

        //Asignamos el nuevo valor.
        this.Nombre = Nombre;
    }

    //Creamos un método set para el número.
    public void SetNumero(long Numero){

        //Asignamos el nuevo valor.
        this.Numero = Numero;
    }

    //Creamos un método que convierte el contacto en la línea que se guarda en el archivo (nombre!número).
    public String ConvertirLinea(){

        //Unimos el nombre y el número con el separador "!", como en el material guía.
        return Nombre + "!" + Numero;
    }

    //Creamos un método que crea un contacto a partir de una línea del archivo (nombre!número).
    public static Contacto DesdeLinea(String Linea){

        //Separamos la línea en el nombre y el número usando el separador "!".
        String[] Partes = Linea.split("!");

        //Retornamos el contacto con el nombre y el número convertido a long.
        return new Contacto(Partes[0], Long.parseLong(Partes[1].trim()));
    }
}
