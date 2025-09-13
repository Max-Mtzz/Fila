//Código elaborado por Max Martínez
import java.util.LinkedList;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
       //Creamos la Fila
        Queue<String> documents = new LinkedList<>();

        //Añadimos los documentos
        documents.add("Recortes.pdf");
        documents.add("Documento.pdf");
        documents.add("Impresiones.pdf");

        //Atendemos el primer documento
        System.out.println("Documento en atención: "+documents.poll()+"\n");
        System.out.println("Documentos en fila: "+documents+"\n");

        //Agregamos otro documento
        documents.add("Tarea.pdf");
        System.out.println("Se añadio un documento nuevo a la fila.\n");

        //Mostramos el estado de la cola
        System.out.println("Documentos en fila: "+documents+"\n");
    }
}
