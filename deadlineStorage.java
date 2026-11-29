
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class deadlineStorage {

    private static final Path FILE = Path.of("deadlines.csv");

    public static ArrayList<Deadline> load() {
        ArrayList<Deadline> deadlines = new ArrayList<>();

        if (!Files.exists(FILE)) {
            return deadlines;
        }
        try {
            for (String s : Files.readAllLines(FILE)) {
                if (s.isBlank()) {
                    continue;
                }
                try {
                    deadlines.add(Deadline.fromCSV(s));
                } catch (IllegalArgumentException | DateTimeParseException e) {
                    System.out.println("Skipping invalid lines: " + s);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + FILE + ": " + e.getMessage());
        }
        return deadlines;
    }

    public static void save(ArrayList<Deadline> deadlines) {
        List<String> lines = new ArrayList<>();
        for (Deadline deadline : deadlines) {
            lines.add(deadline.toCSV());
        }
        try {
            Files.write(FILE, lines);
        } catch (IOException e) {
            System.out.println("Could not write " + FILE + ": " + e.getMessage());
        }
    }
}
