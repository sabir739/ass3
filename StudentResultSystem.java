/*
 * Java Programming – Assignment 03 (Unit 3)
 * Project Title: Student Result Management System Using Exception Handling
 *
 * Student Name  : Sabir
 * Roll No       : 2501011308
 * Programme     : B.Tech CS (Core)
 * Section       : D
 * University    : K.R. Mangalam University
 * Faculty       : Dr. Meenu
 */

import java.util.InputMismatchException;
import java.util.Scanner;

// ===================== Custom Exception Class ==========================
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

// ===================== Student Class ===================================
class Student {

    private int rollNumber;
    private String studentName;
    private int[] marks = new int[3];

    public Student(int rollNumber, String studentName, int[] marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
    }

    // Validate marks (0–100)
    public void validateMarks() throws InvalidMarksException {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 0 || marks[i] > 100) {
                throw new InvalidMarksException("Invalid marks for subject " + (i + 1) + ": " + marks[i]);
            }
        }
    }

    // Calculate average
    public double calculateAverage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / 3.0;
    }

    // Display student result
    public void displayResult() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.print("Marks: ");
        for (int m : marks) System.out.print(m + " ");
        System.out.println();

        double avg = calculateAverage();
        System.out.println("Average: " + avg);

        String result = (avg >= 40) ? "Pass" : "Fail";
        System.out.println("Result: " + result);
    }

    public int getRollNumber() {
        return rollNumber;
    }
}

// ===================== User Interface / Result Manager ==================
class ResultManager {

    private Student[] students = new Student[100];
    private int count = 0;
    private Scanner sc = new Scanner(System.in);

    // Add student with full exception handling
    public void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = readInt();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                marks[i] = readInt();
            }

            Student s = new Student(roll, name, marks);

            // Validate marks
            s.validateMarks();

            students[count++] = s;
            System.out.println("Student added successfully. Returning to main menu...");

        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input type!");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("-----------------------------------------");
        }
    }

    // Show student details by roll number
    public void showStudentDetails() {
        System.out.print("Enter Roll Number to search: ");
        int roll = readInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getRollNumber() == roll) {
                students[i].displayResult();
                System.out.println("Search completed.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }

        System.out.println("-----------------------------------------");
    }

    // Menu-driven program
    public void mainMenu() {
        int choice = 0;

        do {
            System.out.println("\n===== Student Result Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Student Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    showStudentDetails();
                    break;

                case 3:
                    System.out.println("Exiting program. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    // Safe integer input method
    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (Num
