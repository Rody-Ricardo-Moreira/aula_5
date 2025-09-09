/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.verificaprimo;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class VerificaPrimo {

    // Função que verifica se um número é primo
    // Retorna 0 se for primo, 1 se não for primo
    public static int primo(int n) {
        int c = 0; // flag para indicar se encontrou divisor
        int p = 2;

        // Verifica divisores de 2 até n/2
        while (c == 0 && p <= n / 2) {
            if (n % p == 0) {
                c = 1; // encontrou divisor, não é primo
            }
            p++;
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero > 0: ");
        int num = scanner.nextInt();

        int pri = primo(num);

        if (pri == 0) {
            System.out.println(num + " é primo");
        } else {
            System.out.println(num + " não é primo");
        }

        scanner.close();
    }
}