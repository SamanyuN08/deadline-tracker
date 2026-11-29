
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter INPUT_FORMAT
            = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Deadline> deadlines = deadlineStorage.load();

    public static void main(String[] args) {
        sortByDueDate();
        boolean running = true;
        while (running) {
            printMenu();

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" ->
                    addDeadline();
                case "2" ->
                    viewThisWeek();
                case "3" ->
                    viewDeadlines();
                case "4" ->
                    markDeadlineDone();
                case "5" ->
                    deleteDeadline();
                case "6" ->
                    viewByCourse();
                case "7" ->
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
        System.out.println("2. View this Week");
        System.out.println("3. View Deadlines");
        System.out.println("4. Mark Deadline as Done");
        System.out.println("5. Delete Deadline");
        System.out.println("6. View by Course");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addDeadline() {
        String course = promptText("Course (ex: CS 180): ");
        String title = promptText("Title (ex: Project 4): ");
        String type = promptText("Type (ex: Assignment, Quiz, Exam): ");
        LocalDateTime duedate = promptDate();

        deadlines.add(new Deadline(course, title, type, duedate));
        sortByDueDate();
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

    private static void sortByDueDate() {
        deadlines.sort(Comparator.comparing(Deadline::getDue));
    }

    private static void viewThisWeek() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endOfWeek = now.plusDays(7);
        boolean found = false;

        for(int i = 0; i < deadlines.size(); i++) {
            Deadline deadline = deadlines.get(i);
            boolean withinWeek = deadline.getDue().isAfter(now) && deadline.getDue().isBefore(endOfWeek);
            if(!deadline.isDone() && withinWeek) {
                System.out.println((i + 1) + ". " + deadline);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Nothing due this week.");
        }
    }

    private static int promptDeadlineIndex(String action) {
        if(deadlines.isEmpty()) {
            System.out.println("No deadlines available.");
            return -1;
        }
        viewDeadlines();
        while (true) {
            System.out.print("Number to " + action + " (0 to cancel): ");
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if(number == 0) {
                    return -1;
                }
                if(number >= 1 && number <= deadlines.size()) {
                    return number - 1;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Enter a number from 1 to " + deadlines.size() + ", or 0 to cancel: ");
        }
    }

    private static void markDeadlineDone() {
        int index = promptDeadlineIndex("mark as done");
        if(index == -1) {
            return;
        }
        deadlines.get(index).markDone();
        deadlineStorage.save(deadlines);
        System.out.println("Marked done: " + deadlines.get(index).getTitle());
    }

    private static void deleteDeadline() {
        int index = promptDeadlineIndex("delete");
        if (index == -1) {
            return;
        }
        Deadline removed = deadlines.remove(index);
        deadlineStorage.save(deadlines);
        System.out.println("Deleted: " + removed.getTitle());
    }

    private static void viewByCourse() {
        String course = promptText("Course to show (ex: CS 180): ");
        boolean found = false;
        for(int i = 0; i < deadlines.size(); i++) {
            Deadline deadline = deadlines.get(i);
            if(deadline.getCourse().equalsIgnoreCase(course)) {
                System.out.println((i + 1) + ". " + deadline);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Deadlines for " + course + ".");
        }
    }
}
