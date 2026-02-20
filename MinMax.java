import java.util.Scanner;

public class MinMax {

    static int min(int[] arr) {
        int min = arr[0];
        for (int x : arr) if (x < min) min = x;
        return min;
    }

    static int max(int[] arr) {
        int max = arr[0];
        for (int x : arr) if (x > max) max = x;
        return max;
    }

    static int[] minMax(int[] arr) {
        return new int[]{min(arr), max(arr)};
    }

    public static void main(String[] args) {

        // i. Command line
        System.out.println("=== Command Line Array ===");
        if (args.length == 0) {
            System.out.println("No command line arguments provided, skipping.");
        } else {
            int[] cmdArray = new int[args.length];
            for (int i = 0; i < args.length; i++)
                cmdArray[i] = Integer.parseInt(args[i]);
            System.out.println("Min: " + min(cmdArray));
            System.out.println("Max: " + max(cmdArray));
        }

        // ii. Scanner
        System.out.println("\n=== Scanner Array ===");
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements? ");
        int n = sc.nextInt();
        int[] scanArray = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            scanArray[i] = sc.nextInt();
        }
        System.out.println("Min: " + min(scanArray));
        System.out.println("Max: " + max(scanArray));

        // c. Both at once
        int[] result = minMax(scanArray);
        System.out.println("\n=== Both at once ===");
        System.out.println("Min: " + result[0] + ", Max: " + result[1]);
    }
}