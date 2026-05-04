import java.util.*;
class Student {
    int roll_no;
    String name;
    int age;
    String course;

    // Constructor
    Student(int roll_no, String name, int age, String course) {
        this.roll_no = roll_no;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Display student details
    void display() {
        System.out.println("Roll No.: " + roll_no);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("----------------------");
    }
}

public class StudentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Student Management System ---\n1. View Student\n2. Add Students\n3. Search Student\n4. Delete Student\n5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine(); // clear invalid input
            choice = 0;
            continue;
            }
            switch (choice) {
                case 1:
                    viewStudents();
                    break;
                case 2:
                    addStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }
    // View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }
    // Add Student
    static void addStudent() {
        int roll_no;
        while (true) {
            System.out.print("Enter Roll no: ");
            try {
                roll_no = sc.nextInt();
                sc.nextLine(); // clear buffer
                break;
            } catch (InputMismatchException e) {
                System.out.println("Enter valid number!");
                sc.nextLine();
            }
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        students.add(new Student(roll_no, name, age, course));
        System.out.println("Student added successfully!");
    }
    // Search Student
    static void searchStudent() {
        System.out.print("Enter Roll no to search: ");
        int roll_no = sc.nextInt();

        for (Student s : students) {
            if (s.roll_no == roll_no) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }
    // Delete Student
    static void deleteStudent() {
        System.out.print("Enter Roll no to delete: ");
        int roll_no = sc.nextInt();
        Iterator<Student> it = students.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.roll_no == roll_no) {
                it.remove();
                System.out.println("Student deleted!");
                return;
            }
        }

        System.out.println("Student not found!");
    }
}