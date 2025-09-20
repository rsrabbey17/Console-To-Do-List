package org.example;

import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Main {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Console To-Do List Application ===");
        showHelp();

        while (true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine().trim();

            if (input.equals("a")) {
                handleAddCommand(scanner, manager);
            } else if (input.startsWith("v")) {
                handleViewCommand(input, manager);
            } else if (input.startsWith("d")) {
                handleDeleteCommand(input, manager);
            } else if (input.equals("help")) {
                showHelp();
            } else {
                System.out.println("Invalid command. Type 'help' for instructions.");
            }
        }
    }

    private static void handleAddCommand(Scanner scanner, TaskManager manager) {
        System.out.print("Message: ");
        String message = scanner.nextLine().trim();

        System.out.print("Date (dd/MM/yyyy): ");  // Fixed: MM instead of mm
        String date = scanner.nextLine().trim();

        if (isValidDate(date)) {
            manager.addTask(message, date);
        } else {
            System.out.println("Invalid date format. Use dd/MM/yyyy.");
        }
    }

    private static void handleViewCommand(String input, TaskManager manager) {
        String argument = input.substring(1).trim();  // Fixed: remove first character only

        if (argument.isEmpty()) {
            System.out.println("Invalid command. Usage: v<id> or v<date>");
            return;
        }

        if (argument.contains("/")) {
            if (isValidDate(argument)) {
                manager.viewTasksByDate(argument);
            } else {
                System.out.println("Invalid date format. Use: v<dd/MM/yyyy>");
            }
        } else {
            try {
                long id = Long.parseLong(argument);
                manager.viewTaskById(id);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format. ID must be a number.");
            }
        }
    }

    private static void handleDeleteCommand(String input, TaskManager manager) {
        String argument = input.substring(1).trim();  // Fixed: remove first character only

        if (argument.isEmpty()) {
            System.out.println("Invalid command. Usage: d<id>");
            return;
        }

        try {
            long id = Long.parseLong(argument);
            manager.deleteTask(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. ID must be a number.");
        }
    }

    private static void showHelp() {
        System.out.println("\nAvailable Commands:");
        System.out.println("  a              - Add a new task");
        System.out.println("  v<id>          - View task by ID (e.g., v101)");
        System.out.println("  v<date>        - View tasks by date (e.g., v14/09/2025)");
        System.out.println("  d<id>          - Delete task by ID (e.g., d101)");
        System.out.println("  help           - Show this help message");
    }

    private static boolean isValidDate(String date) {
        if (!date.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return false;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");  // Fixed: MM
            sdf.setLenient(false);
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}