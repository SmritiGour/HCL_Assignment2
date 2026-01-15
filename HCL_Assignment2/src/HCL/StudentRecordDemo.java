package HCL;

import java.util.*;
import java.util.regex.*;

// Interface
interface StudentOperations {
    void addStudent();
    void displayStudents();
    void removeStudent(int roll);
    void searchStudent(int roll);
}

// Student class
class Student {
    int roll;
    String name;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }
}

// Main class
public class StudentRecordDemo implements StudentOperations {

    // Using List, ArrayList, Vector
    List<Student> studentList = new ArrayList<>();
    Vector<Student> studentVector = new Vector<>();

    Scanner sc = new Scanner(System.in);

    // REGEX validation for name
    boolean validateName(String name) {
        return Pattern.matches("[A-Za-z ]+", name);
    }

    public void addStudent() {
        try {
            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            if (!validateName(name)) {
                System.out.println("Invalid Name!");
                return;
            }

            Student s = new Student(roll, name);
            studentList.add(s);
            studentVector.add(s);

            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
    }

    public void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : studentList) {
            System.out.println("Roll: " + s.roll + ", Name: " + s.name);
        }
    }

    public void removeStudent(int roll) {
        boolean found = false;

        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.roll == roll) {
                it.remove();
                studentVector.remove(s);
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Student Removed Successfully!");
        else
            System.out.println("Student Not Found!");
    }

    public void searchStudent(int roll) {
        for (Student s : studentList) {
            if (s.roll == roll) {
                System.out.println("Student Found: Roll = " + s.roll + ", Name = " + s.name);
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    public static void main(String[] args) {

        StudentRecordDemo obj = new StudentRecordDemo();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Record Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Remove Student by Roll Number");
            System.out.println("4. Search Student by Roll Number");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    obj.addStudent();
                    break;
                case 2:
                    obj.displayStudents();
                    break;
                case 3:
                    System.out.print("Enter Roll Number: ");
                    obj.removeStudent(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter Roll Number: ");
                    obj.searchStudent(sc.nextInt());
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
    }
}
