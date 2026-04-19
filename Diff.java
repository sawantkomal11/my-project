import java.util.Scanner;

public class Diff {

    // Method to calculate difference
    public static int findDifference(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = findDifference(a, b);

        System.out.println("Difference is: " + result);

        sc.close();
    }
}