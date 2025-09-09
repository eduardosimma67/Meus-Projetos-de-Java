import java.util.Scanner;

public class relatorio {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

            System.out.print("Escreva sua nome aqui:");
              String nome = sc.nextLine();

            System.out.print("Escreva sua idade aqui:");
             int idade = sc.nextInt();

            sc.nextLine();

            System.out.print("Escreva sua país aqui:");
             String País = sc.nextLine();
            
             System.out.print("Escreva seu CPF aqui:");
              String CPF = sc.nextLine();

            sc.nextLine();

             System.out.println("\n========= RELATÓRIO =========");
        System.out.printf("%-10s: %s%n", "Nome", nome);
        System.out.printf("%-10s: %d%n", "Idade", idade);
        System.out.printf("%-10s: %s%n", "País", País);
        System.out.printf("%-10s: %s%n", "CPF", CPF);
        System.out.println("Agradecemos a sua inscrição.");
        System.out.println("=============================");

            sc.close();

    }
}