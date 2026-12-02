# Universidad Nacional de Colombia

**Programación Orientada a Objetos 2026-2S**

## Actividad 6: Interfaz Gráfica y Archivos de Texto - Valor 20%

*   **Nombre del estudiante:** Alejandro Ramos Rincón
*   **Docente:** Walter Hugo Arboleda Mazo

---

### Descripción del Repositorio

Este repositorio contiene la solución a la **Actividad 6** del curso de Programación Orientada a Objetos. La aplicación fue desarrollada en el lenguaje de programación **Java** mediante **interfaz gráfica de usuario** (librería swing) y realiza las cuatro operaciones **CRUD** sobre un archivo de texto, siguiendo el material guía *File handling in Java with CRUD operations* (GeeksforGeeks).

La aplicación administra los contactos de los amigos en el archivo `friendsContact.txt`, donde cada línea guarda un contacto con el formato `nombre!número`; el archivo se lee y se escribe con la clase `RandomAccessFile`. El formulario tiene los campos *Nombre* y *Número*, una tabla (`JTable`) con los contactos del archivo y los botones:

*   **Create:** agrega un contacto al final del archivo (no permite nombres ni números repetidos).
*   **Read:** lee el archivo y muestra todos los contactos en la tabla.
*   **Update:** actualiza el número del contacto con el nombre ingresado, reescribiendo el archivo con ayuda de un archivo temporal.
*   **Delete:** elimina, después de confirmar, el contacto con el nombre ingresado.
*   **Limpiar:** deja en blanco el formulario.

Al seleccionar una fila de la tabla, sus datos se copian en el formulario. Los datos se validan y los mensajes de confirmación y de error se muestran con `JOptionPane`.

### Estructura
El código fuente se encuentra en la carpeta `Codigo fuente`, en el paquete `Contactos`, y cuenta con una clase `Main` que contiene el método `main`. Las clases del modelo tienen métodos get y set para cada atributo; la ventana extiende `JFrame`:

| Clase | Descripción |
|---|---|
| `Contacto` | Contacto con nombre y número; lo convierte a una línea `nombre!número` y lo crea a partir de una línea |
| `ArchivoContactos` | Operaciones CRUD sobre el archivo de texto con `RandomAccessFile` (leer, buscar, crear, actualizar y eliminar) |
| `VentanaPrincipal` | Formulario con los botones Create, Read, Update, Delete y Limpiar, y la tabla de contactos |
| `Main` | Crea el archivo `friendsContact.txt` y la ventana principal |

El archivo `friendsContact.txt` se crea en la carpeta desde donde se ejecuta el programa.

### Documentos y recursos
| Archivo / carpeta | Contenido |
|---|---|
| `Actividad6_POO.pdf` | Documento de entrega: descripción de la aplicación, código fuente, diagrama de clases, diagrama de casos de uso e imágenes de la interfaz de usuario funcionando |
| `Codigo fuente/` | Código fuente de la aplicación (paquete `Contactos`) |
| `Diagramas/` | Diagramas de clases y de casos de uso en draw.io (`.xml`) y exportados a PNG (`.drawio.png`) |
| `Interfaz/` | Imágenes de la interfaz de usuario funcionando |

En el documento se omiten los métodos get y set, tanto en el código como en el diagrama de clases; el código fuente completo está en la carpeta `Codigo fuente`.
