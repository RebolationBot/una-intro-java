import java.util.Scanner;

public class LeituraDadosPessoais {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Lê o nome
        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine();

        // Lê a idade
        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();
        entrada.nextLine(); // consome o ENTER que sobra depois do nextInt

        // Lê a altura como String
        System.out.print("Digite sua altura em metros: ");
        String alturaStr = entrada.nextLine();

        // Substitui vírgula por ponto e converte
        alturaStr = alturaStr.replace(",", ".");
        double altura = Double.parseDouble(alturaStr);

        // Exibe os dados
        System.out.println("\n--- Dados Informados ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Altura: " + altura + " m");

        entrada.close();
    }
}
