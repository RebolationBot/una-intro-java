import java.util.Scanner;

public class EXERCICO_2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Lê o primeiro número
        System.out.print("Digite o primeiro número: ");
        int numero1 = entrada.nextInt();

        // Lê o segundo número
        System.out.print("Digite o segundo número: ");
        int numero2 = entrada.nextInt();

        // Subtração
        int subtracao = numero1 - numero2;
        System.out.println("A subtração do primeiro pelo segundo é: " + subtracao);

        // Multiplicação
        int multiplicacao = numero1 * numero2;
        System.out.println("A multiplicação do primeiro pelo segundo é: " + multiplicacao);

        // Divisão (verificação para não dividir por zero)
        if (numero2 != 0) {
            double divisao = (double) numero1 / numero2; // casting para mostrar resultado decimal
            System.out.println("A divisão do primeiro pelo segundo é: " + divisao);
        } else {
            System.out.println("Não é possível dividir por zero.");
        }

        entrada.close();
    }
}
