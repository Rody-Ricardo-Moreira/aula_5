/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenanomes;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class OrdenaNomes {


    // Função que ordena um vetor de strings em ordem alfabética
    public static void ordena(String[] vet, int tam) {
        for (int i = 0; i < tam - 1; i++) {
            for (int j = i + 1; j < tam; j++) {
                // Compara strings lexicograficamente
                if (vet[i].compareTo(vet[j]) > 0) {
                    // Troca vet[i] e vet[j]
                    String aux = vet[i];
                    vet[i] = vet[j];
                    vet[j] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];

        // Leitura dos nomes
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        // Ordena os nomes
        ordena(nomes, 5);

        // Imprime os nomes ordenados
        System.out.println("\nNOMES ORDENADOS");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + " - " + nomes[i]);
        }

        scanner.close();
    }
}
