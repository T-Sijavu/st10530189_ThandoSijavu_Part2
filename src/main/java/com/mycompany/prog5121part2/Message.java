/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.prog5121part2;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author student
 */

public class Message {

    Scanner input = new Scanner(System.in);

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    static int totalMessages = 0;

    // ---------------- CONSTRUCTOR ----------------
    public Message() {

        Random random = new Random();

        messageID = String.valueOf(
                1000000000L
                + (long) (random.nextDouble() * 9000000000L));

        totalMessages++;

        messageNumber = totalMessages;
    }

    // ---------------- SETTERS ----------------
    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    // ---------------- GETTERS ----------------
    public String getMessageText() {
        return messageText;
    }

    // ---------------- CHECK MESSAGE ID ----------------
    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    // ---------------- CHECK RECIPIENT ----------------
    public String checkRecipientCell() {

        if (recipient.startsWith("+")
                && recipient.length() <= 13) {

            return "Cell phone number successfully captured.";
        } else {

            return "Cell phone number is incorrectly formatted "
                    + "or does not contain an international code.";
        }
    }

    // ---------------- CHECK MESSAGE LENGTH ----------------
    public boolean checkMessageLength() {

        return messageText.length() <= 250;
    }

    // ---------------- CREATE MESSAGE HASH ----------------
    public String createMessageHash() {

        String[] words = messageText.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        messageHash =
                messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + firstWord.toUpperCase()
                + lastWord.toUpperCase();

        return messageHash;
    }

    // ---------------- SEND MESSAGE ----------------
    public String SentMessage() {

        System.out.println("\n1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message");

        System.out.print("Choose option: ");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:

                printMessages();

                return "Message successfully sent.";

            case 2:

                return "Press 0 to delete the message.";

            case 3:

                storeMessage();

                return "Message successfully stored.";

            default:

                return "Invalid option.";
        }
    }

    // ---------------- PRINT MESSAGE ----------------
    public String printMessages() {

        String details =
                "\nMessage ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + messageText;

        System.out.println(details);

        return details;
    }

    // ---------------- RETURN TOTAL ----------------
    public static int returnTotalMessages() {

        return totalMessages;
    }

    // ---------------- STORE MESSAGE ----------------
    public void storeMessage() {

        try {

            FileWriter file = new FileWriter(
                    "storedMessages.json", true);

            file.write("{\n");
            file.write("\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"MessageHash\":\"" + messageHash + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + messageText + "\"\n");
            file.write("}\n");

            file.close();

        } catch (IOException e) {

            System.out.println("Error writing to file.");
        }
    }
}