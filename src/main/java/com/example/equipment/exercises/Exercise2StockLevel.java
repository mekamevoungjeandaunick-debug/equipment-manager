package com.example.equipment.exercises;

import java.util.Scanner;

public class Exercise2StockLevel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of available items: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        if (quantity < 0) {
            System.out.println("Invalid quantity.");
        } else if (quantity == 0) {
            System.out.println("No stock");
        } else if (quantity <= 5) {
            System.out.println("Low stock");
        } else {
            System.out.println("Sufficient stock");
        }

        scanner.close();
    }
}
