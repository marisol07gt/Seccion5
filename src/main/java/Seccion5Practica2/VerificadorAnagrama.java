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
public class VerificadorAnagrama {
   
    public static void main(String[] args) {
        String cadena1 = "parliament";
        String cadena2 = "partial men";
        
        if (esAnagrama(cadena1, cadena2)) {
            System.out.println("'" + cadena1 + "' es anagrama de '" + cadena2 + "'");
        } else {
            System.out.println("NO son anagramas");
        }
        
        // Probar con otro ejemplo
        String cadena3 = "software";
        String cadena4 = "swear oft";
        System.out.println("¿Son anagramas? " + esAnagrama(cadena3, cadena4));
    }
    
    public static boolean esAnagrama(String str1, String str2) {
        // Eliminar espacios y puntuación, y convertir a minúsculas
        String limpia1 = limpiarCadena(str1);
        String limpia2 = limpiarCadena(str2);
        
        // Si las longitudes son diferentes, no pueden ser anagramas
        if (limpia1.length() != limpia2.length()) {
            return false;
        }
        
        // Convertir a arrays de caracteres y ordenar
        char[] arr1 = limpia1.toCharArray();
        char[] arr2 = limpia2.toCharArray();
        
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        // Comparar los arrays ordenados
        return Arrays.equals(arr1, arr2);
    }
    
    public static String limpiarCadena(String str) {
        // Eliminar todo excepto letras y convertir a minúsculas
        return str.replaceAll("[^a-zA-Z]", "").toLowerCase();
    }
}
    

