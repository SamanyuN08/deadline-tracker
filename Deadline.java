
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Deadline {

    private static final DateTimeFormatter DISPLAY_FORMAT
            = DateTimeFormatter.ofPattern("EEE MMM d, h:mm a");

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

    public void markDone() {
        done = true;
    }

    public String toCSV() {
        return course + "," + title + "," + type + "," + due + "," + done;
    }

    public static Deadline fromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Expecting 5 fields but found " + parts.length);
        }
        Deadline deadline = new Deadline(parts[0], parts[1], parts[2], LocalDateTime.parse(parts[3]));
        if (Boolean.parseBoolean(parts[4])) {
            deadline.markDone();
        }
        return deadline;
    }

    public boolean isDueSoon() {
        LocalDateTime now = LocalDateTime.now();
        return !done && due.isAfter(now) && due.isBefore(now.plusHours(48));
    }

    @Override
    public String toString() {
        String status = "";
        if (done) {
            status = "[Done] ";
        } else if (isDueSoon()) {
            status = "[Due Soon] ";
        }
        return status + course + " | " + title + " | " + type
        + " | due " + due.format(DISPLAY_FORMAT);
    }
}
