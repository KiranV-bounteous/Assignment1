package com.bank.A1;

import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        String secretPassword = "Java123";

        Scanner scanner = new Scanner(System.in);
        String enteredPassword;
        
        do {
            System.out.print("Enter the password: ");
            enteredPassword = scanner.nextLine();
            
            if (!enteredPassword.equals(secretPassword)) {
                System.out.println("Incorrect password. Try again.");
            }
            
        } while (!enteredPassword.equals(secretPassword));

        System.out.println("Access Granted");
        
        scanner.close();
    }
}
