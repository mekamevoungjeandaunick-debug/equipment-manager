package com.example.equipment.exercises;

import java.util.Scanner;

public class Exercise1PersonalInfo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter your city: ");
        String city = scanner.nextLine();

        System.out.println();
        System.out.println("=== PERSONAL SUMMARY ===");
        System.out.println("Name: " + name);
        System.out.println("Age:  " + age + " years");
        System.out.println("City: " + city);

        scanner.close();
    }
}
