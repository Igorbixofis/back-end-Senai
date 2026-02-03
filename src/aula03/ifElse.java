package aula03;

import java.util.Scanner;

public class ifElse {
    static void main() {

        //  int idade = 18;
        // if (idade < 18) {
        //     IO.println("Foi barrado na porta!");

        //  } else {
        //IO.println("ta liberado");
        //   }
        //}
        Scanner sc = new Scanner(System.in);
        IO.println("Digite a sua nota:"); // saida de texto no terminal
        int nota1 = sc.nextInt(); // entrada de dados


        IO.println("Digite sua 2°nota");
        int nota2 = sc.nextInt();


        IO.println("Digite sua 3° nota");
        int nota3 = sc.nextInt();


        int media = (nota1 + nota2 + nota3) / 3; // calculo da média
        IO.println("sua média é " + media);

        if (media < 4) {
            IO.println("reprovado");
        }
        if (media <= 6) {
            IO.println("recuperação");
        } else {
            IO.println("aprovado, prepara o churras");
        }
    }
}