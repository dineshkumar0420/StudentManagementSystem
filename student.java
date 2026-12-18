// Student is a model class that implements the grading interface.
public class Student implements GradingPolicy {
    private final String id;
    private String name;
    private String course;
    private double marks;

    public Student(String id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        setMarks(marks);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks = marks;
    }

    public void updateDetails(String name, String course) {
        this.name = name;
        this.course = course;
    }

    @Override
    public String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    @Override
    public String toString() {
        return String.format("%-12s %-22s %-18s %7.2f %5s",
                id, name, course, marks, calculateGrade(marks));
    }
}
