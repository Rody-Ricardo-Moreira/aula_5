/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numerocapicua;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class NumeroCapicua {
    // Função que retorna o número reverso
    public static int reverso(int num) {
        int soma = 0;
        int r;

        while (num != 0) {
            r = num % 10;          // pega o último dígito
            soma = soma * 10 + r;  // adiciona o dígito na posição reversa
            num = num / 10;        // remove o último dígito
        }

        return soma;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite numero: ");
        int n = scanner.nextInt();

        int x = reverso(n);

        System.out.println(n + " - " + x);

        if (x == n) {
            System.out.println("E um numero capicua");
        } else {
            System.out.println("Nao e um numero capicua");
        }

        scanner.close();
    }
}
