import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    int id;
    String name;
    int age;
    String course;
    double marks;

    // Constructor
    Student(int id, String name, int age, String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    // Method to display student details
    void displayStudent() {
        System.out.println("----------------------------------------");
        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Course     : " + course);
        System.out.println("Marks      : " + marks);
        System.out.println("----------------------------------------");
    }
}

// Main class
public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    // Add a student
    static void addStudent() {

        System.out.println("\n========== ADD STUDENT ==========");

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        // Check duplicate ID
        for (Student student : students) {
            if (student.id == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();

        Student student = new Student(id, name, age, course, marks);

        students.add(student);

        System.out.println("\nStudent added successfully!");
    }

    // View all students
    static void viewStudents() {

        System.out.println("\n========== STUDENT LIST ==========");

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search student
    static void searchStudent() {

        System.out.println("\n========== SEARCH STUDENT ==========");

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();

        boolean found = false;

        for (Student student : students) {

            if (student.id == id) {
                student.displayStudent();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Update student
    static void updateStudent() {

        System.out.println("\n========== UPDATE STUDENT ==========");

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;

        for (Student student : students) {

            if (student.id == id) {

                System.out.print("Enter New Name: ");
                student.name = scanner.nextLine();

                System.out.print("Enter New Age: ");
                student.age = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter New Course: ");
                student.course = scanner.nextLine();

                System.out.print("Enter New Marks: ");
                student.marks = scanner.nextDouble();

                System.out.println("\nStudent updated successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Delete student
    static void deleteStudent() {

        System.out.println("\n========== DELETE STUDENT ==========");

        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {

                students.remove(i);

                System.out.println("\nStudent deleted successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        System.out.println("========================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================");

        do {

            System.out.println("\n--------------- MENU ----------------");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("--------------------------------------");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("\nThank you for using Student Management System!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}