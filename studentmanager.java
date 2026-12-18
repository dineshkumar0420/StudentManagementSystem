import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Business logic for enrolment, grading, searching, reporting and persistence.
public class StudentManager {
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final StudentFileHandler fileHandler;

    public StudentManager(String dataFile) {
        fileHandler = new StudentFileHandler(dataFile);
    }

    public void loadFromFile() throws IOException {
        students.clear();
        for (Student student : fileHandler.loadStudents()) {
            students.put(student.getId(), student);
        }
    }

    public void saveToFile() throws IOException {
        fileHandler.saveStudents(new ArrayList<>(students.values()));
    }

    public boolean enrollStudent(String id, String name, String course) {
        if (!isValidField(id) || !isValidField(name) || !isValidField(course)) {
            System.out.println("ID, name and course must be non-empty and cannot contain '|'.");
            return false;
        }
        if (students.containsKey(id)) {
            System.out.println("A student with this ID already exists.");
            return false;
        }

        students.put(id, new Student(id, name, course, 0));
        System.out.println("Student enrolled successfully. Initial marks: 0.");
        return true;
    }

    public boolean assignMarks(String id, double marks) {
        Student student = students.get(id);
        if (student == null) {
            System.out.println("Student ID not found.");
            return false;
        }
        try {
            student.setMarks(marks);
            System.out.println("Marks updated. Grade: " + student.calculateGrade(marks));
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return false;
        }
    }

    public Student searchStudent(String id) {
        return students.get(id);
    }

    public void printReport() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        List<Student> report = new ArrayList<>(students.values());
        report.sort(Comparator.comparing(Student::getName,
                String.CASE_INSENSITIVE_ORDER));

        System.out.println("\\n================ STUDENT REPORT ================");
        System.out.printf("%-12s %-22s %-18s %7s %5s%n",
                "Student ID", "Name", "Course", "Marks", "Grade");
        System.out.println("-------------------------------------------------");
        for (Student student : report) {
            System.out.println(student);
        }
        System.out.println("=================================================");
        System.out.println("Total students: " + students.size());
    }

    public int getStudentCount() {
        return students.size();
    }

    private boolean isValidField(String value) {
        return value != null && !value.trim().isEmpty() && !value.contains("|");
    }
}
