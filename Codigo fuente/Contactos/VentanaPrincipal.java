package Contactos;

//Importamos las clases necesarias para la interfaz gráfica, los eventos y la tabla.
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

//Creación de la clase VentanaPrincipal (formulario para crear, leer, actualizar y eliminar contactos de un archivo de texto).
public class VentanaPrincipal extends JFrame implements ActionListener, ListSelectionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    JPanel PanelFormulario; //Panel con los datos del contacto.
    JLabel Nombre, Numero, Archivo; //Etiquetas de la ventana.
    JTextField CampoNombre, CampoNumero; //Campos de texto del contacto.
    JButton Crear, Leer, Actualizar, Eliminar, Limpiar; //Botones de las operaciones CRUD y para limpiar.
    JTable Tabla; //Tabla con los contactos del archivo.
    DefaultTableModel Modelo; //Modelo de datos de la tabla.
    JScrollPane Desplazamiento; //Barras de desplazamiento de la tabla.
    ArchivoContactos MiArchivo; //Archivo de texto con los contactos.

    //Creamos el constructor de la ventana.
    public VentanaPrincipal(ArchivoContactos MiArchivo){

        //Guardamos el archivo y creamos los componentes gráficos de la ventana.
        this.MiArchivo = MiArchivo;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Contactos de amigos");
        setSize(560, 430);
        setLocationRelativeTo(null);

        //Establecemos que el botón de cerrar termina la aplicación y que el tamaño no se puede cambiar.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le quitamos el layout.
        Contenedor = getContentPane();
        Contenedor.setLayout(null);

        //Creamos el panel del formulario con un borde con título.
        PanelFormulario = new JPanel();
        PanelFormulario.setLayout(null);
        PanelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del contacto"));
        PanelFormulario.setBounds(15, 10, 515, 130);

        //Establecemos la etiqueta y el campo de texto del nombre.
        Nombre = new JLabel("Nombre:");
        Nombre.setBounds(15, 28, 80, 23);
        CampoNombre = new JTextField();
        CampoNombre.setBounds(95, 28, 400, 23);

        //Establecemos la etiqueta y el campo de texto del número.
        Numero = new JLabel("Número:");
        Numero.setBounds(15, 58, 80, 23);
        CampoNumero = new JTextField();
        CampoNumero.setBounds(95, 58, 400, 23);

        //Establecemos los botones Create, Read, Update, Delete y Limpiar, y les agregamos el oyente de eventos.
        Crear = new JButton("Create");
        Leer = new JButton("Read");
        Actualizar = new JButton("Update");
        Eliminar = new JButton("Delete");
        Limpiar = new JButton("Limpiar");
        JButton[] Botones = {Crear, Leer, Actualizar, Eliminar, Limpiar};
        for (int i = 0; i < Botones.length; i++){
            Botones[i].setBounds(15 + 97 * i, 92, 92, 25);
            Botones[i].addActionListener(this);
            PanelFormulario.add(Botones[i]);
        }

        //Añadimos las etiquetas y los campos al panel del formulario.
        PanelFormulario.add(Nombre);
        PanelFormulario.add(CampoNombre);
        PanelFormulario.add(Numero);
        PanelFormulario.add(CampoNumero);

        //Creamos la tabla de contactos (no se puede editar) y le agregamos el oyente de la selección de filas.
        Modelo = new DefaultTableModel(new String[]{"NOMBRE", "NÚMERO"}, 0){
            @Override
            public boolean isCellEditable(int Fila, int Columna){
                return false;
            }
        };
        Tabla = new JTable(Modelo);
        Tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tabla.getSelectionModel().addListSelectionListener(this);
        Desplazamiento = new JScrollPane(Tabla);
        Desplazamiento.setBounds(15, 150, 515, 200);

        //Establecemos la etiqueta con el nombre del archivo de texto.
        Archivo = new JLabel("Archivo: " + new File(MiArchivo.GetNombreArchivo()).getName());
        Archivo.setBounds(15, 358, 515, 23);

        //Añadimos el panel, la tabla y la etiqueta al contenedor de la ventana.
        Contenedor.add(PanelFormulario);
        Contenedor.add(Desplazamiento);
        Contenedor.add(Archivo);
    }

    //Creamos un método que lee el archivo y muestra todos los contactos en la tabla.
    private void MostrarContactos() throws IOException {

        //Borramos las filas de la tabla y agregamos una fila por cada contacto del archivo.
        Modelo.setRowCount(0);
        Vector<Contacto> Contactos = MiArchivo.Leer();
        for (int i = 0; i < Contactos.size(); i++){
            Modelo.addRow(new Object[]{Contactos.elementAt(i).GetNombre(), Contactos.elementAt(i).GetNumero()});
        }
    }

    //Creamos un método que valida el nombre ingresado y lo retorna.
    private String LeerNombre() throws Exception {

        //El nombre es obligatorio y no puede tener el carácter "!", que separa el nombre del número en el archivo.
        String Texto = CampoNombre.getText().trim();
        if (Texto.isEmpty()){
            throw new Exception("El nombre es obligatorio.");
        }
        if (Texto.contains("!")){
            throw new Exception("El nombre no puede tener el carácter \"!\".");
        }
        return Texto;
    }

    //Creamos un método que valida el número ingresado y lo retorna.
    private long LeerNumero() throws Exception {

        //El número es obligatorio, debe ser numérico y positivo.
        String Texto = CampoNumero.getText().trim();
        if (Texto.isEmpty()){
            throw new Exception("El número es obligatorio.");
        }
        try {
            long Valor = Long.parseLong(Texto);
            if (Valor <= 0){
                throw new Exception("El número debe ser positivo.");
            }
            return Valor;
        } catch (NumberFormatException Error){
            throw new Exception("El número debe tener solo dígitos.");
        }
    }

    //Creamos un método que limpia los campos del formulario.
    private void LimpiarCampos(){

        //Dejamos en blanco los campos y quitamos la selección de la tabla.
        CampoNombre.setText("");
        CampoNumero.setText("");
        Tabla.clearSelection();
    }

    //Creamos un método para mostrar un mensaje de información.
    private void MostrarMensaje(String Mensaje){

        //Mostramos el mensaje en un cuadro de diálogo de información.
        JOptionPane.showMessageDialog(this, Mensaje, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
    }

    //Creamos un método para gestionar los eventos de los botones.
    @Override
    public void actionPerformed(ActionEvent Evento){

        try {
            //Create: agrega el contacto al archivo.
            if (Evento.getSource() == Crear){
                Contacto NuevoContacto = new Contacto(LeerNombre(), LeerNumero());
                MiArchivo.Crear(NuevoContacto);
                MostrarContactos();
                LimpiarCampos();
                MostrarMensaje("Contacto agregado: " + NuevoContacto.GetNombre() + " - " + NuevoContacto.GetNumero());
            }

            //Read: lee el archivo y muestra los contactos en la tabla.
            if (Evento.getSource() == Leer){
                MostrarContactos();
                MostrarMensaje("Se leyeron " + Modelo.getRowCount() + " contactos del archivo.");
            }

            //Update: cambia el número del contacto con el nombre ingresado.
            if (Evento.getSource() == Actualizar){
                String ValorNombre = LeerNombre();
                long ValorNumero = LeerNumero();
                MiArchivo.Actualizar(ValorNombre, ValorNumero);
                MostrarContactos();
                LimpiarCampos();
                MostrarMensaje("Contacto actualizado: " + ValorNombre + " - " + ValorNumero);
            }

            //Delete: elimina el contacto con el nombre ingresado, después de confirmar.
            if (Evento.getSource() == Eliminar){
                String ValorNombre = LeerNombre();
                if (MiArchivo.Buscar(ValorNombre) == null){
                    throw new Exception("No existe un contacto con el nombre " + ValorNombre);
                }
                int Respuesta = JOptionPane.showConfirmDialog(this, "¿Desea eliminar el contacto " + ValorNombre + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (Respuesta == JOptionPane.YES_OPTION){
                    MiArchivo.Eliminar(ValorNombre);
                    MostrarContactos();
                    LimpiarCampos();
                    MostrarMensaje("Contacto eliminado: " + ValorNombre);
                }
            }

            //Limpiar: deja en blanco el formulario.
            if (Evento.getSource() == Limpiar){
                LimpiarCampos();
            }
        } catch (IOException Error){
            //Si el archivo no se puede leer o escribir se muestra un mensaje de error.
            JOptionPane.showMessageDialog(this, "Error al acceder al archivo: " + Error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception Error){
            //Si un dato no es válido o el contacto ya existe o no existe se muestra el mensaje de la excepción.
            JOptionPane.showMessageDialog(this, Error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Creamos un método que copia en el formulario el contacto seleccionado en la tabla.
    @Override
    public void valueChanged(ListSelectionEvent Evento){

        //Cuando se selecciona una fila se copian su nombre y su número en los campos.
        int Fila = Tabla.getSelectedRow();
        if (!Evento.getValueIsAdjusting() && Fila >= 0){
            CampoNombre.setText(Modelo.getValueAt(Fila, 0).toString());
            CampoNumero.setText(Modelo.getValueAt(Fila, 1).toString());
        }
    }
}
