import java.io.IOException;
import java.util.Scanner;

// Menu-driven application entry point.
public class Main {
    private static final String DATA_FILE = "students.txt";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager(DATA_FILE);
        Scanner scanner = new Scanner(System.in);

        try {
            manager.loadFromFile();
            System.out.println("Loaded " + manager.getStudentCount() + " student record(s).");
        } catch (IOException ex) {
            System.out.println("Could not load student data: " + ex.getMessage());
        }

        boolean running = true;
        while (running) {
            System.out.println("\\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol student");
            System.out.println("2. Assign / update marks");
            System.out.println("3. Search student");
            System.out.println("4. Display student report");
            System.out.println("5. Save data");
            System.out.println("6. Save and exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid menu number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine().trim();
                    manager.enrollStudent(id, name, course);
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    String gradeId = scanner.nextLine().trim();
                    System.out.print("Enter marks (0-100): ");
                    if (scanner.hasNextDouble()) {
                        double marks = scanner.nextDouble();
                        scanner.nextLine();
                        manager.assignMarks(gradeId, marks);
                    } else {
                        System.out.println("Please enter a valid numeric mark.");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID to search: ");
                    String searchId = scanner.nextLine().trim();
                    Student found = manager.searchStudent(searchId);
                    if (found == null) {
                        System.out.println("Student not found.");
                    } else {
                        System.out.println("\\nStudent found:");
                        System.out.printf("%-12s %-22s %-18s %7s %5s%n",
                                "Student ID", "Name", "Course", "Marks", "Grade");
                        System.out.println(found);
                    }
                    break;

                case 4:
                    manager.printReport();
                    break;

                case 5:
                    save(manager);
                    break;

                case 6:
                    save(manager);
                    running = false;
                    System.out.println("Thank you for using Student Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Select 1 to 6.");
            }
        }

        scanner.close();
    }

    private static void save(StudentManager manager) {
        try {
            manager.saveToFile();
            System.out.println("Student records saved to " + DATA_FILE + ".");
        } catch (IOException ex) {
            System.out.println("Error saving student records: " + ex.getMessage());
        }
    }
}
