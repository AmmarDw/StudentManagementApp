package org.example;

import java.util.Scanner;

/**
 * StudentApp is responsible for application startup and the main menu loop.
 * It delegates all business operations to StudentManagementService.
 */
public class StudentApp {

    private final Scanner scanner = new Scanner(System.in);
    private final StudentManagementService service = new StudentManagementService();

    public static void main(String[] args) {
        new StudentApp().run();
    }

    /**
     * Main loop: prints the menu, reads user choice, and dispatches to service methods.
     */
    private void run() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    service.addStudent(scanner);
                    break;
                case "2":
                    service.removeStudent(scanner);
                    break;
                case "3":
                    service.searchStudent(scanner);
                    break;
                case "4":
                    service.displayAllStudents();
                    break;
                case "5":
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println(); // blank line for readability between operations
        }

        scanner.close();
    }

    /**
     * Prints the main menu of the application.
     */
    private void printMenu() {
        System.out.println("Student Management System");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Search Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }
}