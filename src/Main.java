
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        String nome = "Adrielli Melo";
        String tipoConta = "Corrente";
        double saldo = 900.99;
        int opcaoMenu = 0;
        double valorDoDeposito = 0.00;
        double valorDoPix = 0.00;

        System.out.println("***************");
        System.out.println("\nDados iniciais do cliente: ");
        System.out.println("Nome: " + nome );
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo inicial " + saldo);
        System.out.println("\n***************");

        String menu = """
                ***\nOperações***
                \n1 - Consultar saldo
                2 - Fazer um depósito
                3 - Fazer um pix
                4 - Sair
                """;

        while ( opcaoMenu != 4) {
            System.out.println(menu);
            opcaoMenu = leitura.nextInt();
             if (opcaoMenu == 1 ) {
                System.out.println("Seu saldo é de: " + saldo);
             } else if (opcaoMenu == 2 ) {
                 System.out.println("Informe o valor do depósito");
                 valorDoDeposito = leitura.nextDouble();
                 saldo += valorDoDeposito;
                 System.out.println("O valor R$" + valorDoDeposito + " foi depositado. Seu saldo agora é de: R$" + saldo);
             } else if (opcaoMenu == 3) {
                 System.out.println("Informe o valor do pix:");
                 valorDoPix = leitura.nextDouble();
                 if (valorDoPix > saldo){
                     System.out.println("Você não tem saldo suficiente.");
                 } else {
                     System.out.println("Você fez um pix de R$ " + valorDoPix);
                     saldo -= valorDoPix;
                     System.out.println("Seu saldo agora é de R$ " + saldo);
                 } else if ( opcaoMenu != 4) {
                     System.out.println("Opção inválida");
                 }
             }
        }


    }

}