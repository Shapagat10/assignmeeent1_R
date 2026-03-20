import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Task 1 ---");
        printDigits(54285);

        System.out.println("\n--- Task 2 ---");
        int[] arr2 = {3, 2, 4, 1};
        System.out.println("Average: " + (findSum(arr2, arr2.length) / arr2.length));

        System.out.println("\n--- Task 3 ---");
        System.out.println("7 is " + isPrime(7, 2));

        System.out.println("\n--- Task 4 ---");
        System.out.println("Factorial of 5: " + factorial(5));

        System.out.println("\n--- Task 5 ---");
        System.out.println("5th Fibonacci: " + fibonacci(5));

        System.out.println("\n--- Task 6 ---");
        System.out.println("2^10: " + power(2, 10));

        System.out.println("\n--- Task 7 ---");
        int[] test7 = {1, 2, 3, 4};
        reverseOrder(test7, test7.length - 1);
        System.out.println();

        System.out.println("\n--- Task 8 ---");
        System.out.println("Is '12345' numeric? " + isAllDigits("12345"));

        System.out.println("\n--- Task 9 ---");
        System.out.println("C(2, 1): " + binomial(2, 1));

        System.out.println("\n--- Task 10 ---");
        System.out.println("GCD of 32 and 48: " + gcd(32, 48));
    }

    public static void printDigits(int n) {
        if (n < 10) { System.out.println(n); return; }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static double findSum(int[] arr, int n) {
        if (n <= 0) return 0;
        return findSum(arr, n - 1) + arr[n - 1];
    }

    public static String isPrime(int n, int d) {
        if (n <= 1) return "Composite";
        if (n == 2) return "Prime";
        if (n % d == 0) return "Composite";
        if (d * d > n) return "Prime";
        return isPrime(n, d + 1);
    }

    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    public static void reverseOrder(int[] arr, int index) {
        if (index < 0) return;
        System.out.print(arr[index] + " ");
        reverseOrder(arr, index - 1);
    }

    public static boolean isAllDigits(String s) {
        if (s.isEmpty()) return true;
        if (!Character.isDigit(s.charAt(0))) return false;
        return isAllDigits(s.substring(1));
    }

    public static int binomial(int n, int k) {
        if (k == 0 || k == n) return 1;
        return binomial(n - 1, k - 1) + binomial(n - 1, k);
    }

    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}