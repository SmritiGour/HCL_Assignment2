package HCL;
import java.util.*;
import java.util.regex.*;

// Interface
interface EmployeeOperations {
    void addEmployee();
    void displayEmployees();
    void searchEmployee(int id);
    void removeEmployee(int id);
}

// Employee class
class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

// Main class
public class EmployeeRecordDemo implements EmployeeOperations {

    HashMap<Integer, Employee> hashMap = new HashMap<>();
    Hashtable<Integer, Employee> hashtable = new Hashtable<>();
    TreeMap<Integer, Employee> treeMap = new TreeMap<>();

    Scanner sc = new Scanner(System.in);

    // REGEX for name validation
    boolean validateName(String name) {
        return Pattern.matches("[A-Za-z ]+", name);
    }

    public void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            if (!validateName(name)) {
                System.out.println("Invalid Name!");
                return;
            }

            Employee e = new Employee(id, name);

            hashMap.put(id, e);
            hashtable.put(id, e);
            treeMap.put(id, e);

            System.out.println("Employee Added Successfully!");

        } catch (Exception e) {
            System.out.println("Invalid Input!");
            sc.nextLine();
        }
    }

    public void displayEmployees() {
        if (hashMap.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        for (Employee e : hashMap.values()) {
            System.out.println("ID: " + e.id + ", Name: " + e.name);
        }
    }

    public void searchEmployee(int id) {
        Employee e = hashMap.get(id);
        if (e != null)
            System.out.println("Employee Found: ID=" + e.id + ", Name=" + e.name);
        else
            System.out.println("Employee Not Found!");
    }

    public void removeEmployee(int id) {
        if (hashMap.remove(id) != null) {
            hashtable.remove(id);
            treeMap.remove(id);
            System.out.println("Employee Removed Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    // Demonstrate null key and null value
    void demonstrateNullSupport() {
        System.out.println("\n--- Null Support Demonstration ---");

        // HashMap allows one null key and multiple null values
        hashMap.put(null, new Employee(0, "NullKeyEmployee"));
        hashMap.put(101, null);
        System.out.println("HashMap allows null key & null value.");

        // Hashtable does NOT allow null key or null value
        try {
            hashtable.put(null, new Employee(0, "Test"));
        } catch (Exception e) {
            System.out.println("Hashtable does NOT allow null key/value.");
        }

        // TreeMap does NOT allow null key
        try {
            treeMap.put(null, new Employee(0, "Test"));
        } catch (Exception e) {
            System.out.println("TreeMap does NOT allow null key.");
        }
    }

    public static void main(String[] args) {

        EmployeeRecordDemo obj = new EmployeeRecordDemo();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Record Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Remove Employee by ID");
            System.out.println("5. Demonstrate Null Support");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    obj.addEmployee();
                    break;
                case 2:
                    obj.displayEmployees();
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    obj.searchEmployee(sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter Employee ID: ");
                    obj.removeEmployee(sc.nextInt());
                    break;
                case 5:
                    obj.demonstrateNullSupport();
                    break;
                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 6);
    }
}