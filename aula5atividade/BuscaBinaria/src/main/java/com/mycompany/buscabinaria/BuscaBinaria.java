/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buscabinaria;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class BuscaBinaria {
   
    public static void ordena(int[] vet, int tam) {
        for (int i = 0; i < tam - 1; i++) {
            for (int j = i + 1; j < tam; j++) {
                if (vet[i] > vet[j]) {
                    int aux = vet[i];
                    vet[i] = vet[j];
                    vet[j] = aux;
                }
            }
        }
    }

 
    public static int busca(int[] vet, int tam, int chave) {
        int ini = 0;
        int fim = tam - 1;

        while (ini <= fim) {
            int meio = (ini + fim) / 2;

            if (vet[meio] == chave) {
                return meio;
            } else if (chave < vet[meio]) {
                fim = meio - 1;
            } else {
                ini = meio + 1;
            }
        }

        return -1; // não encontrado
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] num = new int[10];

        
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite numero " + (i + 1) + ": ");
            num[i] = scanner.nextInt();
        }

        System.out.print("Digite numero de busca: ");
        int n = scanner.nextInt();

        
        ordena(num, 10);

        // Realiza a busca binária
        int pos = busca(num, 10, n);

        
        System.out.println("\nVETOR");
        for (int i = 0; i < 10; i++) {
            System.out.println((i + 1) + " - " + num[i]);
        }

        if (pos != -1) {
            System.out.println("\nEncontrado na posicao no vetor: " + (pos + 1));
        } else {
            System.out.println("\nNÃO ENCONTRADO");
        }

        scanner.close();
    }
}

