/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seccion5Practica2;

import java.util.Scanner;

/**
 *
 * @author M. Tovar
 */
public class DecodificarMensaje {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        String mensaje = "";

        // Mapeo de números a letras
        char[] mapa = {' ', 'D', 'W', 'E', 'L', 'H', 'O', 'R'};

        // Pedir 10 números válidos
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese un número (1-7): ");
            int numero = scanner.nextInt();
            while (numero < 1 || numero > 7) {
                System.out.print("Número no válido. Ingrese un número entre 1 y 7: ");
                numero = scanner.nextInt();
            }
            numeros[i] = numero;
        }

        // Decodificar el mensaje
        for (int i = 0; i < 10; i++) {
            mensaje += mapa[numeros[i]];
        }

        System.out.println("Mensaje decodificado: " + mensaje);
    }
}
    

