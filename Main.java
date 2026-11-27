import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("--Deadline Tracker--");

        Deadline project = new Deadline("CS 180", "Project 4", "Assignment",
                LocalDateTime.of(2026, 12, 4, 23, 59));
        Deadline quiz = new Deadline("MA 161", "Quiz 12", "Quiz",
                LocalDateTime.of(2026, 12, 1, 9, 30));

        System.out.println(project);
        System.out.println(quiz);
    }
}