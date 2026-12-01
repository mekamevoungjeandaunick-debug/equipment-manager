package com.example.equipment.exercises;

import java.util.Scanner;

public class Exercise5MenuMethod {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("You chose option 1.");
                    break;
                case 2:
                    System.out.println("You chose option 2.");
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 3);

        scanner.close();
    }

    public static void displayMenu() {
        System.out.println();
        System.out.println("=== MENU ===");
        System.out.println("1. Option one");
        System.out.println("2. Option two");
        System.out.println("3. Quit");
        System.out.print("Choose an option: ");
    }
}
