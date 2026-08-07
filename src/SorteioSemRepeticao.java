import java.util.HashSet;
import java.util.Random;

public class SorteioSemRepeticao {
    public static void main(String[] args) {

        HashSet<Integer> numeros = new HashSet<>();

        Random random = new Random();

        while (numeros.size() < 5) {
            int numero = random.nextInt(10) + 1;
            numeros.add(numero);
        }

        System.out.println("Números sorteados:");

        for (int numero : numeros) {
            System.out.println(numero);
        }
    }
}
