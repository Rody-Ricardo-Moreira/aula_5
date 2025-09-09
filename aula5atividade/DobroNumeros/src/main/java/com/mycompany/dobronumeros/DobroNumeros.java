/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dobronumeros;
import java.util.Scanner;

/**
 *
 * @author rodyr
 */
public class DobroNumeros {

    // Função que recebe um número inteiro e retorna o dobro dele
    public static int dobro(int x) {
        return x * 2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Loop para ler 3 números
        for (int i = 0; i < 3; i++) {
            System.out.print("Digite numero: ");
            int numero = scanner.nextInt();

            // Chama a função dobro e imprime o resultado
            int resultado = dobro(numero);
            System.out.println("dobro: " + resultado);
        }

        scanner.close();
    }
}
