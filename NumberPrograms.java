public class NumberPrograms {
    
    public static void printMultiplicationTable(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    public static int sumOfEvenNumbers(int from, int to) {
        int sum = 0;
        for (int i = from; i <= to; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static int countVowels(String s) {
        int count = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void printFibonacci(int count) {
        int a = 0, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println(); // Adds a clean line break at the end
    }

    public static void main(String[] args) {
        printMultiplicationTable(5);
        
        System.out.println("\nSum of even numbers (1-10): " + sumOfEvenNumbers(1, 10));
        System.out.println("Sum of even numbers (10-20): " + sumOfEvenNumbers(10, 20));
        System.out.println("Sum of even numbers (2-8): " + sumOfEvenNumbers(2, 8));
        
        System.out.println("\nVowels in 'Hello': " + countVowels("Hello"));
        System.out.println("Vowels in 'Programming': " + countVowels("Programming"));
        System.out.println("Vowels in 'Java': " + countVowels("Java"));
        
        System.out.print("\nFibonacci: ");
        printFibonacci(10);
    }
}