package com.bank.A1;

import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        

        System.out.print("Enter a single alphabetical character: ");
        String input = scanner.next();

        if (input.length() != 1) {
            System.out.println("Error: Please enter exactly one character.");
            scanner.close();
            return;
        }

        char ch = Character.toLowerCase(input.charAt(0));
        
        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(input + " is a vowel.");
                break;
            case 'b':
            case 'c':
            case 'd':
            case 'f':
            case 'g':
            case 'h':
            case 'j':
            case 'k':
            case 'l':
            case 'm':
            case 'n':
            case 'p':
            case 'q':
            case 'r':
            case 's':
            case 't':
            case 'v':
            case 'w':
            case 'x':
            case 'y':
            case 'z':
                System.out.println(input + " is a consonant.");
                break;
            default:
                System.out.println("Error: Please enter a valid alphabetical character.");
                break;
        }
        
        scanner.close();
    }
}
