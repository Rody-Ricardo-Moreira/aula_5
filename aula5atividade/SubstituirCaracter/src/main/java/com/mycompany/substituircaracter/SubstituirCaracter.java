/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.substituircaracter;
import java.util.Scanner;
/**
 *
 * @author rodyr
 */
public class SubstituirCaracter {


    // Função que substitui todas as ocorrências do caractere x por '*'
    // Retorna o total de substituições feitas
    public static int substituir(char[] vet, int tam, char x) {
        int cont = 0;
        for (int i = 0; i < tam; i++) {
            if (vet[i] == x) {
                vet[i] = '*';
                cont++;
            }
        }
        return cont;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[10];
        char caractereParaSubstituir = 'c'; // caractere a ser substituído

        // Leitura das 10 palavras
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite palavra em letras minusculas " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
            // Converte a palavra para vetor de caracteres para modificar
            char[] chars = nomes[i].toCharArray();

            // Substitui o caractere e obtém o total de substituições
            substituir(chars, chars.length, caractereParaSubstituir);

            // Atualiza a palavra no vetor com a palavra modificada
            nomes[i] = new String(chars);
        }

        // Imprime as palavras modificadas
        for (int i = 0; i < 10; i++) {
            System.out.println((i + 1) + " - " + nomes[i]);
        }

        scanner.close();
    }
}

  
