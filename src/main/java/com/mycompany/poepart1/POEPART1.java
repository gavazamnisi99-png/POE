/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poepart1;
 import java.util.Scanner;
/**
 *
 * @author Student
 */
public class POEPART1 {

   

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        login login = new login();

        System.out.println("=== REGISTRATION ===");

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter SA cell number (e.g. +27831234567): ");
        String cell = input.nextLine();

        String registrationMessage = login.registerUser(username, password, cell, firstName, lastName);
        System.out.println(registrationMessage);

        // Proceed if registration successful
        if (registrationMessage.equals("User successfully registered.")) {

            System.out.println("\n=== LOGIN ===");

            System.out.print("Enter username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter password: ");
            String loginPass = input.nextLine();

            boolean loginStatus = login.loginUser(loginUser, loginPass);

            System.out.println(login.returnLoginStatus(loginStatus));
        }

        input.close();
    }
}
