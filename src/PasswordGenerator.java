
    
import java.security.SecureRandom;
import java.util.*;

public class PasswordGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generatePassword(char digits[], int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = RANDOM.nextInt(digits.length);
            sb.append(digits[idx]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int length = 10;
            int choice = 1;
            String password;
            String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()_+-";
            char[] digits = str.toCharArray();
            
            while (choice == 1) {
                password = generatePassword(digits, length);
                System.out.println("Your Password : " + password);
                System.out.print("Generate one more? (1 = yes, 0 = no): ");
                choice = sc.nextInt();
                System.out.println("\n");
            }
        }
    }

}

