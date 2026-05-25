/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.prog5121part2;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author student
 */
public class PROG5121Part2 {

   static Scanner input = new Scanner(System.in);

    // ---------------- USERNAME CHECK ----------------
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // ---------------- PASSWORD CHECK ----------------
    public static boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.matches(regex, password);
    }

    // ---------------- PHONE CHECK ----------------
    public static boolean checkCellPhoneNumber(String number) {
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, number);
    }

    // ---------------- REGISTER USER ----------------
    public static String registerUser(String username, String password) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted.";
        }

        return "Username and password successfully captured.";
    }

    // ---------------- LOGIN USER ----------------
    public static boolean loginUser(String username, String password,
            String storedUsername, String storedPassword) {

        return username.equals(storedUsername)
                && password.equals(storedPassword);
    }

    // ---------------- LOGIN STATUS ----------------
    public static String returnLoginStatus(boolean status) {

        if (status) {
            return "\nWelcome back it is great to see you again";
        } else {
            return "Username or password incorrect.";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        String storedUsername;
        String storedPassword;
        String cellPhone;

        // ---------------- REGISTRATION ----------------
        String username;

        while (true) {

            System.out.print("Enter Username(must contain '_' and max 5 characters): ");
            username = input.nextLine();

            if (checkUserName(username)) {
                break;
            }

            System.out.println("Username incorrectly formatted.");
        }

        String password;

        while (true) {

            System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special char): ");
            password = input.nextLine();

            if (checkPasswordComplexity(password)) {
                break;
            }

            System.out.println("Password incorrectly formatted.");
        }

        System.out.println(registerUser(username, password));

        storedUsername = username;
        storedPassword = password;

        // ---------------- PHONE NUMBER ----------------
        while (true) {

            System.out.print("Enter Cell Phone Number (+27 followed by 9 digits): ");
            cellPhone = input.nextLine();

            if (checkCellPhoneNumber(cellPhone)) {

                System.out.println("Cell phone number successfully captured.");
                break;
            }

            System.out.println("Cell number incorrectly formatted.");
        }

        // ---------------- LOGIN ----------------
        boolean status;

        while (true) {

            System.out.print("Enter Username: ");
            String loginUser = input.nextLine();

            System.out.print("Enter Password: ");
            String loginPass = input.nextLine();

            status = loginUser(loginUser, loginPass,
                    storedUsername, storedPassword);

            System.out.println(returnLoginStatus(status));

            if (status) {
                break;
            }
        }

        // ---------------- QUICKCHAT ----------------
        if (status) {

            System.out.println("\nWelcome to QuickChat.");

            System.out.print("How many messages would you like to send? ");
            int totalMessages = input.nextInt();
            input.nextLine();

            int option;

            do {

                System.out.println("\n----- MENU -----");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");

                System.out.print("Choose option: ");
                option = input.nextInt();
                input.nextLine();

                switch (option) {

                    case 1:

                        for (int i = 0; i < totalMessages; i++) {

                            Message msg = new Message();

                            System.out.println("\nMessage " + (i + 1));

                            System.out.print("Enter recipient number: ");
                            msg.setRecipient(input.nextLine());

                            System.out.print("Enter message: ");
                            msg.setMessageText(input.nextLine());

                            System.out.println(msg.checkRecipientCell());

                            if (msg.checkMessageLength()) {

                                System.out.println("Message ready to send.");

                                msg.createMessageHash();

                                System.out.println(msg.SentMessage());

                            } else {

                                int extra =
                                        msg.getMessageText().length() - 250;

                                System.out.println(
                                        "Message exceeds 250 characters by "
                                        + extra);
                            }
                        }

                        System.out.println(
                                "\nTotal messages sent: "
                                + Message.returnTotalMessages());

                        break;

                    case 2:
                        System.out.println("Coming Soon.");
                        break;

                    case 3:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } while (option != 3);
        }
    }
}