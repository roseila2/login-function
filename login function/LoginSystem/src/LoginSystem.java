import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        String validUsername = "admin";
        String validPassword = "password123";
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;

        // Allow 3 login attempts
        while (attempts < 3) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            // Comment: Username entry captured

            System.out.print("Enter password: ");
            String password = "";
            StringBuilder maskedPassword = new StringBuilder();
            // Mask password input with '*'
            for (int i = 0; i < password.length(); i++) {
                maskedPassword.append('*');
            }
            // Use Console for secure password input (if available)
            char[] passArray = System.console().readPassword();
            if (passArray != null) {
                password = new String(passArray);
            }
            // Comment: Password entry masked with '*'

            // Check credentials
            if (username.equals(validUsername) && password.equals(validPassword)) {
                System.out.println("Login successful!");
                break;
            } else {
                System.out.println("Invalid username or password. Try again.");
                attempts++;
            }
        }
        if (attempts == 3) {
            System.out.println("Maximum attempts reached. Access denied.");
        }
        // Comment: End of login process
    }
}