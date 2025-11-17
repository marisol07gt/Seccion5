/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seccion5;

import java.util.Scanner;

/**
 *
 * @author M. Tovar
 */
public class AdmisionUniversidad {
    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("¿Cuál es su clasificación en el instituto? (1 para el más alto, 2 para el segundo, otro para ninguno): ");
        int ranking = scanner.nextInt();
        System.out.print("¿Cuántos estudiantes hay en su instituto? ");
        int numEstudiantes = scanner.nextInt();
        System.out.print("¿Cuál es su nota media? ");
        double gpa = scanner.nextDouble();
        System.out.print("¿Cuál es su puntuación SAT? ");
        int sat = scanner.nextInt();

        boolean admision = false;

        // Criterio 1: Ranking y número de estudiantes
        if ((ranking == 1 || ranking == 2) && numEstudiantes >= 1400) {
            admision = true;
        } 
        // Criterio 2: GPA >= 4.0 y SAT >= 1100
        else if (gpa >= 4.0 && sat >= 1100) {
            admision = true;
        }
        // Criterio 3: GPA >= 3.5 y SAT >= 1300
        else if (gpa >= 3.5 && sat >= 1300) {
            admision = true;
        }
        // Criterio 4: GPA >= 3.0 y SAT >= 1500
        else if (gpa >= 3.0 && sat >= 1500) {
            admision = true;
        }

        if (admision) {
            System.out.println("Felicidades, cumple con los requisitos de admisión.");
        } else {
            System.out.println("Lo sentimos, no cumple con los requisitos de admisión.");
        }
    }
}
    

