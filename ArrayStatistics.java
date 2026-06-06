import java.util.Scanner;

public class ArrayStatistics {
    static int sum(int[] arr) {
        int s = 0;
        for (int n : arr) s += n;
        return s;
    }

    static double average(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    static int max(int[] arr) {
        int m = arr[0];
        for (int n : arr) if (n > m) m = n;
        return m;
    }

    static int min(int[] arr) {
        int m = arr[0];
        for (int n : arr) if (n < m) m = n;
        return m;
    }

    static int countAboveAverage(int[] arr) {
        double avg = average(arr);
        int count = 0;
        for (int n : arr) if (n > avg) count++;
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[10];
        
        System.out.println("Enter 10 student marks:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
        
        System.out.println("\n--- Statistics ---");
        System.out.println("Sum = " + sum(marks));
        System.out.println("Average = " + average(marks));
        System.out.println("Max = " + max(marks));
        System.out.println("Min = " + min(marks));
        System.out.println("Above Average Count = " + countAboveAverage(marks));
        
        sc.close();
    }
}