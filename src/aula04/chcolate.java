package aula04;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class chcolate {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite um numero:");

        List<Integer> numeros = new ArrayList();
        int numero = sc.nextInt();
        int numero1 = sc.nextInt();
        numeros.add(numero);
        numeros.add(numero1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(5);

        for (int num : numeros) {
            IO.println(num);

         int soma = numeros.get(0) + numeros.get(1);
            IO.println("resultado é: " + soma);
        }
    }
}
