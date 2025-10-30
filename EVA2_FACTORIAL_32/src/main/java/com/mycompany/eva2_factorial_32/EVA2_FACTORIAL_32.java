/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_factorial_32;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_FACTORIAL_32 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int numero;
        int factorial = 1;

        System.out.print("Ingresa un número: ");
        numero = captu.nextInt();

        for (int i = numero; i >= 1; i--) {
            factorial = factorial * i;
        }

        System.out.println("El factorial de " + numero + " es: " + factorial);

        captu.close();
    }
}
        
    

