package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * StudentManagementService encapsulates the business logic of the application.
 * It is responsible for:
 *  - Creating new students with validated data.
 *  - Removing students.
 *  - Searching students.
 *  - Displaying students.
 *
 * All user-interaction (reading from Scanner) for these operations is handled here,
 * so that StudentApp is only responsible for the high-level control flow (menu & loop).
 */
public class StudentManagementService {

    /**
     * In-memory storage for students.
     * In a real system this could be a database.
     */
    private final List<Student> students = new ArrayList<>();

    /**
     * Adds a new student to the list.
     * This method:
     *  - Reads a valid name (no digits) from the user.
     *  - Displays the GradesEnum values as a numbered list.
     *  - Lets the user choose a grade by entering its number.
     *  - Creates a Student with an auto-generated studentId.
     *
     * @param scanner Scanner used to read user input.
     */
    public void addStudent(Scanner scanner) {
        String name = readValidName(scanner);
        GradesEnum grade = readGrade(scanner);

        Student student = new Student(name, grade);
        students.add(student);

        System.out.println("Student added with ID: " + student.getStudentId());
    }

    /**
     * Reads and validates a student name that contains only letters and spaces.
     * If the input is invalid, the user is asked again.
     */
    private String readValidName(Scanner scanner) {
        while (true) {
            System.out.print("Enter student name (letters and spaces only): ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }

            // Regex: only letters (A-Z or a-z) and spaces.
            if (!name.matches("[A-Za-z ]+")) {
                System.out.println("Name must not contain numbers or symbols.");
                continue;
            }

            return name;
        }
    }

    /**
     * Displays the list of GradesEnum values with descriptions
     * and lets the user choose by entering a number.
     * The menu is repeated until the user enters a valid integer in range.
     */
    private GradesEnum readGrade(Scanner scanner) {
        GradesEnum[] values = GradesEnum.values();

        while (true) {
            System.out.println("Choose a grade from the list below:");

            for (int i = 0; i < values.length; i++) {
                GradesEnum grade = values[i];
                // Numbered list: 1. A+ (95 - 100)
                System.out.printf("%d. %s (%s)%n",
                        i + 1,
                        grade.getLabel(),
                        grade.getDescription());
            }

            System.out.print("Enter grade number: ");
            String input = scanner.nextLine();

            try {
                int index = Integer.parseInt(input) - 1;
                if (index >= 0 && index < values.length) {
                    return values[index];
                }
            } catch (NumberFormatException ignored) {
                // fall through to error message
            }

            System.out.println("Please choose a correct number from the list.");
        }
    }

    /**
     * Reads an integer from the user with validation.
     * This method is reused by remove and search operations.
     */
    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();

            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    /**
     * Removes a student by ID.
     * Internally calls readInt to get the ID from the user.
     *
     * @param scanner Scanner used to read user input.
     */
    public void removeStudent(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students to remove.");
            return;
        }

        displayAllStudents();

        int id = readInt(scanner, "Enter student ID to remove: ");

        boolean removed = students.removeIf(s -> s.getStudentId() == id);

        if (removed) {
            System.out.println("Student removed.");
        } else {
            System.out.println("No student found with that ID.");
        }
    }

    /**
     * Searches for a student.
     *
     * @param scanner Scanner used to read user input.
     */
    public void searchStudent(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students to search.");
            return;
        }

        int id = readInt(scanner, "Enter student ID to search: ");

        for (Student student : students) {
            if (student.getStudentId() == id) {
                System.out.println("Student found: " + student);
                return;
            }
        }

        System.out.println("Student not found.");
    }

    /**
     * Displays all students in the system.
     * If the list is empty, a friendly message is printed.
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("Current students:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
