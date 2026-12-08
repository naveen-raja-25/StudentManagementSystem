
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<Student>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadStudents();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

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
                    saveStudents();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        Student s = new Student(id, name, department, age);
        students.add(s);

        saveStudents();

        System.out.println("Student added successfully!");
    }

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
        } else {
            for (Student s : students) {
                s.displayStudent();
            }
        }
    }

    public static Student findStudent(int id) {

        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }

        return null;
    }

    public static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            s.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(id);

        if (s != null) {

            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Department: ");
            s.department = sc.nextLine();

            System.out.print("Enter New Age: ");
            s.age = sc.nextInt();

            saveStudents();

            System.out.println("Student updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    public static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        Student s = findStudent(id);

        if (s != null) {
            students.remove(s);
            saveStudents();
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void saveStudents() {

        try {
            PrintWriter pw = new PrintWriter(new FileWriter("students.txt"));

            for (Student s : students) {
                pw.println(s.id + "," + s.name + "," +
                           s.department + "," + s.age);
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Error saving student records!");
        }
    }

    public static void loadStudents() {

        try {
            File file = new File("students.txt");

            if (!file.exists()) {
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String department = data[2];
                int age = Integer.parseInt(data[3]);

                students.add(new Student(id, name, department, age));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading student records!");
        }
    }
}
