package HCL;


import java.util.*;
import java.util.regex.*;

// Interface
interface CampusOperations {
    void addRecord();
    void showRecords();
    void findById(int id);
    void deleteById(int id);
}

// Student entity (NEW NAME)
class CampusStudent {
    int studentId;
    String studentName;
    String studentCourse;
    int studentMarks;

    public CampusStudent(int studentId, String studentName, String studentCourse, int studentMarks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentCourse = studentCourse;
        this.studentMarks = studentMarks;
    }
}

// Main class (NEW NAME)
public class CampusStudentManager implements CampusOperations {

    ArrayList<CampusStudent> list = new ArrayList<>();
    HashMap<Integer, CampusStudent> map = new HashMap<>();
    Set<String> courseSet = new HashSet<>();

    Scanner sc = new Scanner(System.in);

    // REGEX validation
    boolean validText(String text) {
        return Pattern.matches("[A-Za-z ]+", text);
    }

    public void addRecord() {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            if (!validText(name) || !validText(course)) {
                System.out.println("Invalid Name or Course!");
                return;
            }

            CampusStudent cs = new CampusStudent(id, name, course, marks);
            list.add(cs);
            map.put(id, cs);
            courseSet.add(course);

            System.out.println("Student Record Added Successfully!");
        } catch (Exception e) {
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
    }

    public void showRecords() {
        if (list.isEmpty()) {
            System.out.println("No Records Available!");
            return;
        }

        for (CampusStudent s : list) {
            System.out.println(
                s.studentId + "  " + s.studentName + "  " +
                s.studentCourse + "  " + s.studentMarks
            );
        }
    }

    public void findById(int id) {
        CampusStudent s = map.get(id);
        if (s != null) {
            System.out.println("Record Found:");
            System.out.println(
                s.studentId + "  " + s.studentName + "  " +
                s.studentCourse + "  " + s.studentMarks
            );
        } else {
            System.out.println("Student Not Found!");
        }
    }

    public void deleteById(int id) {
        CampusStudent s = map.remove(id);
        if (s != null) {
            list.remove(s);
            System.out.println("Student Record Deleted!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    void showCourses() {
        if (courseSet.isEmpty()) {
            System.out.println("No Courses Available!");
            return;
        }

        System.out.println("Available Courses:");
        for (String c : courseSet) {
            System.out.println(c);
        }
    }

    public static void main(String[] args) {

        CampusStudentManager obj = new CampusStudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Campus Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Remove Student by ID");
            System.out.println("5. Display Courses");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: obj.addRecord(); break;
                case 2: obj.showRecords(); break;
                case 3:
                    System.out.print("Enter ID: ");
                    obj.findById(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    obj.deleteById(sc.nextInt());
                    break;
                case 5: obj.showCourses(); break;
                case 6: System.out.println("Program Ended."); break;
                default: System.out.println("Invalid Choice!");
            }
        } while (choice != 6);
    }
}
