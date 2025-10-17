import java.util.Scanner;

public class PalindromeDemo {

    // Check if a string is a palindrome (ignores case and non-alphanumeric if asked)
    public static boolean isPalindromeString(String s, boolean ignoreNonAlphaNumeric) {
        if (s == null) return false;
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char ci = s.charAt(i);
            char cj = s.charAt(j);

            if (ignoreNonAlphaNumeric) {
                while (i < j && !Character.isLetterOrDigit(ci)) {
                    i++;
                    ci = s.charAt(i);
                }
                while (i < j && !Character.isLetterOrDigit(cj)) {
                    j--;
                    cj = s.charAt(j);
                }
            }

            if (Character.toLowerCase(ci) != Character.toLowerCase(cj)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    // Check if an integer is a palindrome (non-negative)
    public static boolean isPalindromeNumber(int n) {
        if (n < 0) return false; // negative numbers not considered palindromes here
        int original = n;
        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;
            // Avoid overflow for extreme cases (not necessary for typical int ranges)
            if (reversed > (Integer.MAX_VALUE - digit) / 10) return false;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example 1: String palindrome
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        boolean strPal = isPalindromeString(input, true); // set true to ignore punctuation & spaces
        System.out.println("Is palindrome (ignoring non-alphanumerics)? " + strPal);

        // Example 2: Integer palindrome
        System.out.print("Enter a non-negative integer: ");
        if (sc.hasNextInt()) {
            int num = sc.nextInt();
            boolean numPal = isPalindromeNumber(num);
            System.out.println("Is integer palindrome? " + numPal);
        } else {
            System.out.println("Invalid integer input.");
        }

        sc.close();
    }
}
