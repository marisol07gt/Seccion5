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
public class PesoPlanetas {
   


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su peso en la Tierra (en lbs): ");
        double peso = scanner.nextDouble();
        System.out.println("Seleccione un planeta:");
        System.out.println("1. Mercurio");
        System.out.println("2. Venus");
        System.out.println("3. Marte");
        System.out.println("4. Júpiter");
        System.out.println("5. Saturno");
        System.out.println("6. Urano");
        System.out.println("7. Neptuno");
        int opcion = scanner.nextInt();

        double factor = 0;
        String planeta = "";

        switch (opcion) {
            case 1:
                factor = 0.38;
                planeta = "Mercurio";
                break;
            case 2:
                factor = 0.91;
                planeta = "Venus";
                break;
            case 3:
                factor = 0.38;
                planeta = "Marte";
                break;
            case 4:
                factor = 2.36;
                planeta = "Júpiter";
                break;
            case 5:
                factor = 0.92;
                planeta = "Saturno";
                break;
            case 6:
                factor = 0.89;
                planeta = "Urano";
                break;
            case 7:
                factor = 1.13;
                planeta = "Neptuno";
                break;
            default:
                System.out.println("Opción no válida.");
                return;
        }

        double pesoPlaneta = peso * factor;
        System.out.println("Your weight on " + planeta + " is " + pesoPlaneta + " lbs.");
    }
}
    

