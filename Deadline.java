import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Deadline {
    private static final DateTimeFormatter DISPLAY_FORMAT = 
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String course;
    private final String title;
    private final String type;
    private final LocalDateTime due;
    private boolean done;

    public Deadline(String course, String title, String type, LocalDateTime due) {
        this.course = course;
        this.title = title;
        this.type = type;
        this.due = due;
        this.done = false;
    }

    public String getCourse() {
        return course;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getDue() {
        return due;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone(boolean done) {
        done = true;
    }

    @Override
    public String toString() {
        return course + " | " + title + " | " + type 
        + " | due " + due.format(DISPLAY_FORMAT);
    }
}