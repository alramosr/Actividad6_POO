package Contactos;

//Creación clase Main.
public class Main {
    public static void main(String[] args){

        //Creación del archivo de contactos friendsContact.txt, en la carpeta desde donde se ejecuta el programa.
        ArchivoContactos MiArchivo = new ArchivoContactos("friendsContact.txt");

        //Creación de la ventana principal.
        VentanaPrincipal MiVentanaPrincipal = new VentanaPrincipal(MiArchivo);

        //Hacemos visible la ventana principal.
        MiVentanaPrincipal.setVisible(true);

    }
}
