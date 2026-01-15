package HCL;

import java.util.Scanner;
import java.util.regex.*;

public class RegexValidation {

    // Validate Mobile Number (10 digits)
    static boolean validateMobile(String mobile) {
        return Pattern.matches("[0-9]{10}", mobile);
    }

    // Validate Email ID
    static boolean validateEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email);
    }

    // Validate Username (only letters, min 4 chars)
    static boolean validateUsername(String username) {
        return Pattern.matches("[A-Za-z]{4,}", username);
    }

    // Validate Password (min 6 chars, 1 digit)
    static boolean validatePassword(String password) {
        return Pattern.matches("(?=.*\\d).{6,}", password);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        try {
            do {
                System.out.println("\n--- REGEX INPUT VALIDATION ---");
                System.out.println("1. Validate Mobile Number");
                System.out.println("2. Validate Email ID");
                System.out.println("3. Validate Username");
                System.out.println("4. Validate Password");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.nextLine();
                        if (validateMobile(mobile))
                            System.out.println("Welcome! Valid Mobile Number.");
                        else
                            System.out.println("Invalid Mobile Number.");
                        break;

                    case 2:
                        System.out.print("Enter Email ID: ");
                        String email = sc.nextLine();
                        if (validateEmail(email))
                            System.out.println("Welcome! Valid Email ID.");
                        else
                            System.out.println("Invalid Email ID.");
                        break;

                    case 3:
                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();
                        if (validateUsername(username))
                            System.out.println("Welcome! Valid Username.");
                        else
                            System.out.println("Invalid Username.");
                        break;

                    case 4:
                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();
                        if (validatePassword(password))
                            System.out.println("Welcome! Valid Password.");
                        else
                            System.out.println("Invalid Password.");
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } catch (Exception e) {
            System.out.println("Error: Invalid Input");
        }

        sc.close();
    }
}
