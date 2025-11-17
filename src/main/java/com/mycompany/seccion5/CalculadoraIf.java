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
public class CalculadoraIf {
    


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.print("Ingrese el operador (+, -, *, /, %): ");
        char operador = scanner.next().charAt(0);

        double resultado = 0;
        if (operador == '+') {
            resultado = num1 + num2;
        } else if (operador == '-') {
            resultado = num1 - num2;
        } else if (operador == '*') {
            resultado = num1 * num2;
        } else if (operador == '/') {
            if (num2 != 0) {
                resultado = num1 / num2;
            } else {
                System.out.println("Error: División por cero.");
                return;
            }
        } else if (operador == '%') {
            if (num2 != 0) {
                resultado = num1 % num2;
            } else {
                System.out.println("Error: Módulo por cero.");
                return;
            }
        } else {
            System.out.println("Operador no válido.");
            return;
        }
        System.out.println("Resultado: " + resultado);
    }
}
    

