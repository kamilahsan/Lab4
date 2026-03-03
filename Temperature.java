import java.util.Scanner;

/**
 * Program Description
 * Asks user for a number and unit (F or C), converts temperature, Loops until user says no
 *
 * @author Kamil Ahsan
 * @version v1.0
 * @since 3/2/2026
 */

public class Temperature {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        double inputTemp;
        double output;
        char inputUnit;
        String again;

        do {
            System.out.print("Enter a whole number, a space, and C or F (ie 100 F converts to Cels): ");
            inputTemp = keyboard.nextDouble();
            inputUnit = keyboard.next().toUpperCase().charAt(0);

            while (inputUnit != 'C' && inputUnit != 'F') {
                System.out.print("Enter C to convert to F or vice versa: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }

            if (inputUnit == 'F') {
                output = ((double)(inputTemp) - 32) * 5.0 / 9.0;
                System.out.printf("%.0fF converted is: %.1fC%n", inputTemp, output);
            } else {
                output = (double)(inputTemp) * 9.0 / 5.0 + 32;
                System.out.printf("%.0fC converted is: %.1fF%n", inputTemp, output);
            }

            System.out.print("Do you want to calculate another temp? If so, enter yes otherwise no: ");
            again = keyboard.next();

        } while (again.equalsIgnoreCase("yes"));

    } 
}