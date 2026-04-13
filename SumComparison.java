import java.util.Scanner;

public class SumComparison {

    // Recursive method
    public static int recursiveSum(int n) {
        if (n == 1)
            return 1;
        return n + recursiveSum(n - 1);
    }

    // Formula method
    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        // Check natural number
        if (n <= 0) {
            System.out.println("Not a natural number");
            return;
        }

        int recSum = recursiveSum(n);
        int formSum = formulaSum(n);

        System.out.println("Sum using recursion: " + recSum);
        System.out.println("Sum using formula: " + formSum);

        // Compare results
        if (recSum == formSum)
            System.out.println("Both results are correct and equal ✅");
        else
            System.out.println("Results are NOT equal ❌");

        sc.close();
    }
}