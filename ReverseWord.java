import java.util.Scanner;

/**
 * Program Description
 * Reads a line of words and checks if moving the first letter to the end and spelling backwards gives the original word
 *
 * @author Kamil Ahsan
 * @version v1.0
 * @since 3/2/2026
 */

public class ReverseWord {
    public static void main(String[] args) {
        String word, remaining, combined, flipped;
        char firstLetter;

        Scanner keyboard = new Scanner(System.in);

        do {
            System.out.print("Enter words separated by a space ending with the word quit: ");
            word = keyboard.next().toLowerCase();

            while (!word.equals("quit")) {
                combined = "";
                flipped = "";

                firstLetter = word.charAt(0);
                remaining = word.substring(1);
                combined = remaining + firstLetter;

                for (int i = combined.length() - 1; i >= 0; i--) {
                    flipped += combined.charAt(i);
                }

                if (flipped.equals(word)) {
                    System.out.println(word + " works");
                } else {
                    System.out.println(word + " does not work");
                }

                word = keyboard.next().toLowerCase();
            }

            System.out.print("Enter yes to process another line? ");

        } while (keyboard.next().equalsIgnoreCase("yes"));

    }
}