/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek12;

/**
 *
 * @author HP
 */

    class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Person {
    private int age;

    public Person(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("❌ Invalid age! Must be 18 or above.");
        }
        this.age = age;
        System.out.println("✅ Person created successfully. Age: " + age);
    }
}

public class w1204 {
    public static void main(String[] args) {
        try {
            Person p1 = new Person(21);  // Valid
            Person p2 = new Person(15);  // Throws exception
        } catch (InvalidAgeException e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        System.out.println("Program executed completely.");
    }
}
