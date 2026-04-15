import java.util.Random;
import java.util.Scanner;

public class Adivina {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numeroSecreto = rand.nextInt(100) + 1;
        int intento = -1;

        System.out.println("Adivina el número (1-100)");

        while (intento != numeroSecreto) {
            System.out.print("Tu intento: ");
            intento = sc.nextInt();

            if (intento < numeroSecreto) {
                System.out.println("Más alto");
            } else if (intento > numeroSecreto) {
                System.out.println("Más bajo");
            } else {
                System.out.println("¡Correcto!");
            }
        }

        sc.close();
    }
}