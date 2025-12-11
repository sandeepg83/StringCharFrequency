package org.example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Character Frequency Counter
 *
 * Description:
 * ------------
 * Reads a string from the console and calculates how many times each
 * character appears, preserving the order of their first appearance.
 *
 * Why LinkedHashMap?
 * -------------------
 * LinkedHashMap maintains insertion order, allowing output to follow the
 * same order as characters first appeared in the input string.
 *
 * Efficiency:
 * -----------
 * - Runs in O(n) time (single pass)
 * - Uses O(k) space (k = unique character count)
 * - Avoids toCharArray() to prevent extra memory allocation for large strings
 *
 * Assumptions:
 * ------------
 * 1. Case Sensitive: 'A' and 'a' are treated as different characters.
 * 2. Whitespace Handling:
 *      - Whitespace characters are counted.
 *      - By default, spaces are NOT shown in the final printed output.
 * 3. Special Characters: All symbols, digits, and punctuation are counted.
 * 4. Unicode: Works for UTF-16 characters, but surrogate pairs (emoji) may
 *    appear as two separate char units. Can be extended using codePoints().
 * 5. User Input: One line string is read using Scanner.nextLine().
 *
 * Edge Case Behavior:
 * -------------------
 * - Empty input prints: "No characters to analyze."
 * - Large inputs handled efficiently with minimal extra memory.
 * - Order is preserved exactly as entered.
 */

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string:");

        String input = scanner.nextLine();
        scanner.close();

        if (input == null || input.isEmpty()) {
            System.out.println("No characters to analyze.");
            return;
        }

        String result = countCharacterFrequency(input);
        System.out.println(result);
    }

    /**
     * Counts character occurrences while maintaining first appearance order.
     *
     * @param text input string
     * @return formatted output such as "h:1, e:1, l:3, ..."
     */
    public static String countCharacterFrequency(String text) {

        Map<Character, Integer> freqMap = new LinkedHashMap<>();

        // Efficient: avoids creating a full char[] copy
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        StringBuilder sb = new StringBuilder();

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            char c = entry.getKey();

            // Optional: skip spaces in the printed output
            if (c == ' ') continue;

            sb.append(c).append(":").append(entry.getValue()).append(", ");
        }

        // Remove final comma + space
        if (sb.length() > 2) {
            sb.setLength(sb.length() - 2);
        }

        return sb.toString();
    }
}
