package aula1;

import java.util.Scanner;

public class EntradaDeDados {
    static void main() {
//        Scanner banana = new Scanner(System.in);
//
//        String nome = banana.next();
//
//        IO.println(nome);

        Scanner sc = new Scanner(System.in);
        IO.println("Digite o seu nome:");
        String nome = sc.next();
        IO.println(nome);

        IO.println("Digite seu peso");
        int peso = sc.nextInt();
        IO.println(peso);

        IO.println("digite sua idade");
        int idade = sc.nextInt();
        IO.println(idade);

        IO.println("digite sua altura");
        double altura = sc.nextDouble();
        IO.println(altura);

        double IMC = peso / (altura * 2);

        IO.println("O seu imc é:" + IMC);

        if (IMC <= 18.5) {
            IO.println("Voce está abaixo do peso, consulte um médico");
        }
        if (IMC > 18.5 && IMC <= 24.9) {
        }
    }
}