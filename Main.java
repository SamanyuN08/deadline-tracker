import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter INPUT_FORMAT =    
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Deadline> deadlines = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();

            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> addDeadline();
                case "2" -> viewDeadlines();
                case "3" , "4" -> System.out.println("Not implemented yet.");
                case "5" -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            } 
        }
        System.out.println("Exiting Deadline Tracker. Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("-- Deadline Tracker --");
        System.out.println("1. Add Deadline");
        System.out.println("2. View Deadlines");
        System.out.println("3. Mark Deadline as Done");
        System.out.println("4. Delete Deadline");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addDeadline() {
        System.out.println("Course (ex: CS 180): ");
        String course = scanner.nextLine();
        System.out.println("Title (ex: Project 4): ");
        String title = scanner.nextLine();
        System.out.println("Type (ex: Assignment, Quiz, Exam): ");
        String type = scanner.nextLine();
        System.out.println("Due Date (yyyy-MM-dd HH:mm , ex: 2026-12-02 23:59): ");
        LocalDateTime duedate = LocalDateTime.parse(scanner.nextLine(), INPUT_FORMAT);

        deadlines.add(new Deadline(course, title, type, duedate));
        System.out.println("Added " + title);
    }

    private static void viewDeadlines() {
        if (deadlines.isEmpty()) {
            System.out.println("No deadlines yet.");
            return;
        }
        for(int i = 0; i < deadlines.size(); i++) {
            System.out.println((i+1) + ". " + deadlines.get(i));
        }
    }

}