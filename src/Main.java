import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("Digite um número no qual deseja fazer a tabuada:");
            int num = in.nextInt();

            int i = 1;
            while (i <= 10) {
                System.out.println(num + "x" + i + "=" + (num * i));
                i++;
            }

            System.out.println("Deseja continuar? Digite 1 para sim e 2 para não");
            opcao = in.nextInt();
            in.nextLine();

            if (opcao == 1) {
                System.out.println("Digite uma palavra ou frase: ");
                String frase = in.nextLine();
                System.out.println(frase);
            } else {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            }

        } while (opcao == 1);
    }
}