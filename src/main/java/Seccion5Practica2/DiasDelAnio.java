/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seccion5Practica2;

/**
 *
 * @author M. Tovar
 */
public class DiasDelAnio {
    
    public static void main(String[] args) {
        String[] diasSemana = {"Domingo", "Lunes", "Martes", "Miércoles", 
                              "Jueves", "Viernes", "Sábado"};
        
        // Suponiendo que el 1 de enero es domingo (índice 0)
        int diaInicial = 0;
        
        for (int dia = 1; dia <= 365; dia++) {
            int indiceDia = (diaInicial + dia - 1) % 7;
            System.out.println("Día " + dia + ": " + diasSemana[indiceDia]);
        }
    }
}
    

