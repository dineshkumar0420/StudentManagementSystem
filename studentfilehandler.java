import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

// Handles loading and saving student records in a text file.
public class StudentFileHandler {
    private final Path filePath;

    public StudentFileHandler(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public List<Student> loadStudents() throws IOException {
        List<Student> students = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return students;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\\\|", -1);
                if (parts.length != 4) {
                    System.err.println("Skipping invalid record at line " + lineNumber);
                    continue;
                }

                try {
                    String id = parts[0];
                    String name = parts[1];
                    String course = parts[2];
                    double marks = Double.parseDouble(parts[3]);

                    if (id.isEmpty() || name.isEmpty() || course.isEmpty()) {
                        throw new IllegalArgumentException("Empty student field");
                    }

                    students.add(new Student(id, name, course, marks));
                } catch (IllegalArgumentException ex) {
                    System.err.println("Skipping invalid record at line "
                            + lineNumber + ": " + ex.getMessage());
                }
            }
        }

        return students;
    }

    public void saveStudents(List<Student> students) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (Student student : students) {
                // Pipe characters are not allowed in fields (validated by the manager).
                writer.write(student.getId() + "|" + student.getName() + "|"
                        + student.getCourse() + "|" + student.getMarks());
                writer.newLine();
            }
        }
    }
}
