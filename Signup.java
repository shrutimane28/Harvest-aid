
import java.util.Scanner;

public class Signup {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Harvest Aid Project Signup!");

        // Collect user details
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        // Validate basic input (email format and password length)
        if (!email.contains("@")) {
            System.out.println("Invalid email. Please enter a valid email address.");
        } else if (password.length() < 6) {
            System.out.println("Password too short. It should be at least 6 characters long.");
        } else {
            // Registration success
            System.out.println("\nThank you for signing up, " + name + "!");
            System.out.println("Your email " + email + " has been registered successfully.");
        }

        sc.close();
    }
}
