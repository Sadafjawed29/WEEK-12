/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek12;

/**
 *
 * @author HP
 */
public class w1201 {
    // Method that may throw ArithmeticException
    public static void divide(int a, int b) {
        int result = a / b;  // May cause divide-by-zero
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {
        int[] denominators = {2, 1, 0, -1, 5};

        for (int i = 0; i < denominators.length; i++) {
            try {
                System.out.println("Dividing 10 by " + denominators[i]);
                divide(10, denominators[i]);
            } catch (ArithmeticException e) {
                System.out.println("⚠️ Error: Division by zero is not allowed!");
            }
        }

        System.out.println("Program completed successfully.");
    }
}
