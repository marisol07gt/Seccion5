/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seccion5Practica2;

/**
 *
 * @author M. Tovar
 */
public class BusquedaCadena {

    public static void main(String[] args) {
        String texto = "Hola mundo Java";
        int i = 0;
        
        while (i < texto.length()) {
            if (texto.charAt(i) == ' ') {
                System.out.println("Espacio encontrado en posición: " + i);
                break; // Termina el ciclo inmediatamente
            }
            i++;
        }
    }
}
    

