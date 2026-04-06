import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number, temp, count = 0;

        // Input
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        temp = number;

        // Count digits
        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        // Array to store digits
        int[] digits = new int[count];

        // Frequency array for digits 0 to 9
        int[] frequency = new int[10];

        temp = number;

        // Store digits in array
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        // Find frequency
        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;
        }

        // Display digits
        System.out.print("Digits in the number: ");
        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display frequency
        System.out.println("\nFrequency of each digit:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " occurs " + frequency[i] + " times");
            }
        }

        sc.close();
    }
}