
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter INPUT_FORMAT
            = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Deadline> deadlines = deadlineStorage.load();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" ->
                    addDeadline();
                case "2" ->
                    viewDeadlines();
                case "3", "4" ->
                    System.out.println("Not implemented yet.");
                case "5" ->
                    running = false;
                default ->
                    System.out.println("Invalid choice. Please try again.");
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
        String course = promptText("Course (ex: CS 180): ");
        String title = promptText("Title (ex: Project 4): ");
        String type = promptText("Type (ex: Assignment, Quiz, Exam): ");
        LocalDateTime duedate = promptDate();

        deadlines.add(new Deadline(course, title, type, duedate));
        deadlineStorage.save(deadlines);
        System.out.println("Added " + title);
    }

    private static void viewDeadlines() {
        if (deadlines.isEmpty()) {
            System.out.println("No deadlines yet.");
            return;
        }
        for (int i = 0; i < deadlines.size(); i++) {
            System.out.println((i + 1) + ". " + deadlines.get(i));
        }
    }

    private static String promptText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Not allowed. Please try again.");
            } else if (input.contains(",")) {
                System.out.println("Commas are not allowed. Please try again.");
            } else {
                return input;
            }
        }
    }

    private static LocalDateTime promptDate() {
        while (true) {
            System.out.println("Due Date (yyyy-MM-dd HH:mm, ex: 2026-12-02 23:59): ");
            String input = scanner.nextLine().trim();
            try {
                LocalDateTime date = LocalDateTime.parse(input, INPUT_FORMAT);
                if (date.isBefore(LocalDateTime.now())) {
                    System.out.println("Date Invalid. Enter a FUTURE date.");
                } else {
                    return date;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }
    }
}
