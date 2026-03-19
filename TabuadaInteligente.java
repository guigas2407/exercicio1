import java.util.Scanner;

public class TabuadaInteligente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro positivo: ");
        int numero = scanner.nextInt();

        if (numero <= 0) {
            System.out.println("Número inválido. Por favor, digite um número maior que zero.");
        } else {
            System.out.println("\n--- Tabuada do " + numero + " ---");

            for (int i = 1; i <= 10; i++) {
                int resultado = numero * i;

                String parOuImpar;

                if (resultado % 2 == 0) {
                    parOuImpar = "Par";
                } else {
                    parOuImpar = "Ímpar";
                }

                System.out.println(numero + " x " + i + " = " + resultado + " (" + parOuImpar + ")");
            }
        }

        scanner.close();
    }
}