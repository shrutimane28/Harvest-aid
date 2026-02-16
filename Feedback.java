
import java.util.Scanner;

public class Feedback {

    public static void main(String[] args) {
        // Sample credentials for validation (in a real-world app, use a database)
        String validUsername = "user123";
        String validPassword = "password123";

        Scanner sc = new Scanner(System.in);

        // Collect username and password
        System.out.print("Enter your username: ");
        String username = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        // Validate credentials
        if (username.equals(validUsername) && password.equals(validPassword)) {
            System.out.println("\nLogin successful! Welcome to the feedback page.");
            // Optionally, direct to feedback page logic can be added here
        } else {
            System.out.println("\nLogin failed. Please check your username and password and try again.");
        }

        sc.close();
    }
}
