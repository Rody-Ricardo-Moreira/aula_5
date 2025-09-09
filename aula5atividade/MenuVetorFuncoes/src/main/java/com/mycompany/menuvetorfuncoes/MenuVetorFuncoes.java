/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.menuvetorfuncoes;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class MenuVetorFuncoes {

    public static void entrada(int[] vet, int t, Scanner scanner) {
        System.out.println("\nEntrada do VETOR");
        for (int i = 0; i < t; i++) {
            System.out.print("Digite numero " + (i + 1) + ": ");
            vet[i] = scanner.nextInt();
        }
    }

    
    public static void imprime(int[] vet, int t) {
        System.out.println("\nVETOR");
        for (int i = 0; i < t; i++) {
            System.out.println((i + 1) + " - " + vet[i]);
        }
    }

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
        System.out.println("\nVetor ordenado com sucesso!");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] num = new int[5];
        boolean flag = false; // indica se os dados foram inseridos
        int op;

        do {
            System.out.println("\n\nMENU VETOR - FUNCAO");
            System.out.println("1 Dados do VETOR");
            System.out.println("2 Ordena VETOR");
            System.out.println("3 Imprime VETOR");
            System.out.println("4 Sai do programa");
            System.out.print("OPCAO: ");
            op = scanner.nextInt();

            switch (op) {
                case 1:
                    entrada(num, 5, scanner);
                    flag = true;
                    break;
                case 2:
                    if (flag) {
                        ordena(num, 5);
                    } else {
                        System.out.println("\nEscolha primeiro opcao 1");
                    }
                    break;
                case 3:
                    if (flag) {
                        imprime(num, 5);
                    } else {
                        System.out.println("\nEscolha primeiro opcao 1");
                    }
                    break;
                case 4:
                    System.out.println("\nSaindo do Algoritmo");
                    break;
                default:
                    System.out.println("\nOpcao invalida");
            }
        } while (op != 4);

        scanner.close();
    }
}
