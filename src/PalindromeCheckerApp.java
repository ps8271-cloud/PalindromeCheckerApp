public class PalindromeCheckerApp {

    private static final String APP_NAME = "Palindrome Checker";
    private static final String APP_VERSION = "1.0.0";

    public static void main(String[] args) {
        displayWelcomeMessage();
        System.out.println("Application is ready to process palindromes...");
    }

    private static void displayWelcomeMessage() {
        System.out.println("==================================");
        System.out.println("Welcome to " + APP_NAME);
        System.out.println("Version: " + APP_VERSION);
        System.out.println("==================================");
    }
}

public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {

        // Hardcoded string (String Literal)
        String word = "madam";

        // Variable to store reversed string
        String reversed = "";

        // Reverse the string using loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Check palindrome using if-else
        if (word.equals(reversed)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }
}
