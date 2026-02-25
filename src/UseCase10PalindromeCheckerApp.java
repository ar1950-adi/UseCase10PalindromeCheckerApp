public class UseCase10PalindromeCheckerApp {

    public static void main(String[] args) {

        // Original string with spaces and mixed case
        String original = "A man a plan a canal Panama";

        // Normalize: remove spaces and convert to lowercase
        String normalized = original.replaceAll("\\s+", "").toLowerCase();

        // Use previous recursive logic
        if (isPalindrome(normalized, 0, normalized.length() - 1)) {
            System.out.println("\"" + original + "\" is a Palindrome (ignoring case & spaces)");
        } else {
            System.out.println("\"" + original + "\" is NOT a Palindrome");
        }
    }

    // Recursive method
    public static boolean isPalindrome(String str, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        return isPalindrome(str, start + 1, end - 1);
    }
}