import java.util.Scanner;

public class SomaDoisNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Lê o primeiro número
        System.out.print("Digite o primeiro número: ");
        int numero1 = entrada.nextInt();

        // Lê o segundo número
        System.out.print("Digite o segundo número: ");
        int numero2 = entrada.nextInt();

        // Calcula a soma
        int soma = numero1 + numero2;

        // Exibe o resultado
        System.out.println("A soma dos dois números é: " + soma);

        entrada.close();
    }
}
