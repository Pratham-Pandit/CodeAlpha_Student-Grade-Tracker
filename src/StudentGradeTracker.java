import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Student Grade Tracker
 * Console-based Java application with exception handling
 * and option to save summary report to a text file.
 */
class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }
}

public class StudentGradeTracker {

    // Read valid integer safely
    private static int readValidInt(Scanner scanner, String message, int minValue) {
        while (true) {
            System.out.print(message);
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // consume newline

                if (value < minValue) {
                    System.out.println("❌ Value must be at least " + minValue);
                } else {
                    return value;
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine(); // clear buffer
            }
        }
    }

    // Read non-empty string safely
    private static String readValidString(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty.");
            } else {
                return input;
            }
        }
    }

    // Save summary report to text file
    private static void saveToFile(ArrayList<Student> students,
            double average,
            int highest,
            int lowest) {

        try (FileWriter writer = new FileWriter("Student_Summary_Report.txt")) {

            writer.write("STUDENT SUMMARY REPORT\n");
            writer.write("======================\n");
            writer.write(String.format("%-20s %s%n", "Name", "Grade"));
            writer.write("----------------------\n");

            for (Student s : students) {
                writer.write(String.format("%-20s %d%n",
                        s.getName(), s.getGrade()));
            }

            writer.write("\nAverage Grade : " + String.format("%.2f", average));
            writer.write("\nHighest Grade : " + highest);
            writer.write("\nLowest Grade  : " + lowest);

            System.out.println("\n✅ Summary successfully saved to file:");
            System.out.println("📄 Student_Summary_Report.txt");

        } catch (IOException e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        try {
            int numberOfStudents = readValidInt(
                    scanner, "Enter number of students: ", 1);

            for (int i = 0; i < numberOfStudents; i++) {
                System.out.println("\nStudent " + (i + 1));

                String name = readValidString(
                        scanner, "Enter student name: ");

                int grade;
                while (true) {
                    grade = readValidInt(
                            scanner, "Enter student grade (0 - 100): ", 0);
                    if (grade <= 100)
                        break;
                    System.out.println("❌ Grade cannot exceed 100.");
                }

                students.add(new Student(name, grade));
            }

            // Calculations
            int total = 0;
            int highest = students.get(0).getGrade();
            int lowest = students.get(0).getGrade();

            for (Student s : students) {
                int g = s.getGrade();
                total += g;
                if (g > highest)
                    highest = g;
                if (g < lowest)
                    lowest = g;
            }

            double average = (double) total / students.size();

            // Display summary
            System.out.println("\n=================================");
            System.out.println("        STUDENT SUMMARY REPORT");
            System.out.println("=================================");
            System.out.printf("%-20s %s%n", "Name", "Grade");
            System.out.println("---------------------------------");

            for (Student s : students) {
                System.out.printf("%-20s %d%n",
                        s.getName(), s.getGrade());
            }

            System.out.println("\nAverage Grade : " + String.format("%.2f", average));
            System.out.println("Highest Grade : " + highest);
            System.out.println("Lowest Grade  : " + lowest);

            // Ask to save file
            System.out.print("\nDo you want to save the summary to a file? (yes/no): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("yes") || choice.equals("y")) {
                saveToFile(students, average, highest, lowest);
            } else {
                System.out.println("📌 Summary not saved.");
            }

        } catch (Exception e) {
            System.out.println("❌ Unexpected error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("\nProgram ended safely.");
        }
    }
}
