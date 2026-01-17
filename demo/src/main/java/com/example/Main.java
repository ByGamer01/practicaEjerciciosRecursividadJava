package com.example;

import java.util.Scanner;

public class Main {


    public static int sum_of_digits(int n) {
        // Caso Base
        if (n <= 10) {
            return n;
        }
        // Caso Recursivo
        return (n % 10) + sum_of_digits(n / 10);

    }
    public static int reduction_of_digits(int n) {
        // Caso Base
        if (n <= 10) {
            return n;
        }
        // Caso recursivo
        return reduction_of_digits(sum_of_digits(n));
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // nombre natural
        System.out.println(reduction_of_digits(n));

        sc.close();
    }
}
/*
 * Escriviu una funció reduction_of_digits (int x) que, donat un nombre
 * natural x, retorni la reducció dels seus dígits. En aquest problema, reduir
 * els dígits d’un nombre significa calcular la suma dels seus dígits. Si la
 * suma té un sol dígit, aquest és el resultat final. En cas contrari, el mateix
 * procés s’ha d’aplicar recursivament a la suma obtinguda fins a obtenir un
 * únic dígit. La funció s’ha d’implementar utilitzant recursivitat.
 * 
 * 
 * Entrada
 * L’entrada consisteix en un nombre natural x.
 * 
 * Sortida
 * La funció ha de retornar un enter que representi la reducció dels dígits
 * de x.
 * 
 */