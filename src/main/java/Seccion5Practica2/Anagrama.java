/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seccion5Practica2;

import java.util.Arrays;

/**
 *
 * @author M. Tovar
 */
public class Anagrama {
    ain(String[] args) {
        String str1 = "parliament";
        String str2 = "partial men";

        // Eliminar espacios y puntuación, y convertir a minúsculas
        str1 = str1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        str2 = str2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        // Ordenar los caracteres
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Comparar
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Son anagramas.");
        } else {
            System.out.println("No son anagramas.");
        }
    }
}
    

