import java.util.Scanner;

public class ReverseNumberArray {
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

        // Arrays
        int[] digits = new int[count];
        int[] reverse = new int[count];

        temp = number;

        // Store digits in array
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        // Store reverse digits in another array
        for (int i = 0; i < count; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        // Display original digits
        System.out.print("Digits in the number: ");
        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }

        // Display reversed digits
        System.out.print("\nReversed number digits: ");
        for (int i = 0; i < count; i++) {
            System.out.print(reverse[i] + " ");
        }

        // Display reversed number
        System.out.print("\nReversed number: ");
        for (int i = 0; i < count; i++) {
            System.out.print(reverse[i]);
        }

        sc.close();
    }
}