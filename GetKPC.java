
import java.util.*;

class GetKPC {

    // Mapping from numbers to corresponding characters (like on a phone keypad)
    static Character[][] numberToCharMap;

    // Recursive function to generate and return all possible words
    private static List<String> printWords(int[] numbers, int len, int numIndex, String s) {
        // Base case: If all digits are processed, return the current string in a list
        if (len == numIndex) {
            return new ArrayList<>(Collections.singleton(s));
        }

        // List to store all possible words formed so far
        List<String> stringList = new ArrayList<>();

        // Skip invalid digits (0 or 1)
        if (numbers[numIndex] < 2 || numbers[numIndex] > 9) {
            return printWords(numbers, len, numIndex + 1, s);
        }

        // Iterate through the characters corresponding to the current digit
        for (Character ch : numberToCharMap[numbers[numIndex]]) {
            // Append the character and recursively call for the next digit
            stringList.addAll(printWords(numbers, len, numIndex + 1, s + ch));
        }

        return stringList;
    }

    // Wrapper function to start the recursive function and print the result
    private static void printWords(int[] numbers) {
        generateNumberToCharMap(); // Generate the mapping from digits to characters
        List<String> stringList = printWords(numbers, numbers.length, 0, ""); // Start recursion

        // Print results
        if (stringList.isEmpty()) {
            System.out.println("No valid combinations.");
        } else {
            stringList.forEach(System.out::println);
        }
    }

    // Function to generate the mapping of digits to corresponding characters
    private static void generateNumberToCharMap() {
        numberToCharMap = new Character[10][];
        numberToCharMap[0] = new Character[]{}; // No characters for '0'
        numberToCharMap[1] = new Character[]{}; // No characters for '1'
        numberToCharMap[2] = new Character[]{'a', 'b', 'c'};
        numberToCharMap[3] = new Character[]{'d', 'e', 'f'};
        numberToCharMap[4] = new Character[]{'g', 'h', 'i'};
        numberToCharMap[5] = new Character[]{'j', 'k', 'l'};
        numberToCharMap[6] = new Character[]{'m', 'n', 'o'};
        numberToCharMap[7] = new Character[]{'p', 'q', 'r', 's'};
        numberToCharMap[8] = new Character[]{'t', 'u', 'v'};
        numberToCharMap[9] = new Character[]{'w', 'x', 'y', 'z'};
    }

    // Main method - Entry point of the program
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of digits: ");
        int n = scn.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the digits:");
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }

        printWords(arr);

        scn.close();
    }
}
