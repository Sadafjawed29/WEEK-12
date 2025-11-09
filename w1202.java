/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek12;

/**
 *
 * @author HP
 */ 
import java.io.*;

   

public class w1202 { {

    // Third function – throws a checked exception
    static void readFile() throws IOException {
        throw new IOException("File not found!");
    }

    // Second function – declares that it throws the exception
    static void processFile() throws IOException {
        readFile();
    }

    // First function – handles it using try-catch
    public static void main(String[] args) {
        try {
            processFile(); // This may throw IOException
        } catch (IOException e) {
            System.out.println("⚠️ Exception handled in main(): " + e.getMessage());
        }

        System.out.println("Program continues after handling exception.");
    }
}



}
