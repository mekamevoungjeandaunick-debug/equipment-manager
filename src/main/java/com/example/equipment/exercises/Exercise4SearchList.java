package com.example.equipment.exercises;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercise4SearchList {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Laptop");
        names.add("Printer");
        names.add("Projector");
        names.add("Router");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an equipment name to search: ");
        String searchName = scanner.nextLine();

        boolean found = false;
        for (String name : names) {
            if (name.equalsIgnoreCase(searchName)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found: " + searchName);
        } else {
            System.out.println("Not found: " + searchName);
        }

        scanner.close();
    }
}
