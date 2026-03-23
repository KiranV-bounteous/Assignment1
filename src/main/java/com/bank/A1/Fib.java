package com.bank.A1;

import java.util.Scanner;

public class Fib {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        

        System.out.print("How many Fibonacci terms do you want to see? ");
        int n = scanner.nextInt();
        

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            scanner.close();
            return;
        }

        long first = 0, second = 1;
        
        System.out.print("Fibonacci sequence: ");
        
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            long next = first + second;
            first = second;
            second = next;
        }
        
        System.out.println();
        scanner.close();
    }
}
