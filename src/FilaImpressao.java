import java.util.LinkedList;

public class FilaImpressao {
    public static void main(String[] args) {

        LinkedList<String> fila = new LinkedList<>();

        fila.add("Documento 1");
        fila.add("Documento 2");
        fila.add("Documento 3");

        fila.remove(1);

        System.out.println("Fila após a impressão:");

        for (String documento : fila) {
            System.out.println(documento);
        }
    }

}
