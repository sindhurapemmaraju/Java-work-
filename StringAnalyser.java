import java.util.Scanner;

public class StringAnalyser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a sentence to analyze: ");
        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");
        
        int vowels = 0;
        for (char c : sentence.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                vowels++;
            }
        }
        
        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        
        System.out.println("\n--- Analysis Results ---");
        System.out.println("Characters: " + sentence.length());
        System.out.println("Words: " + words.length);
        System.out.println("Vowels: " + vowels);
        System.out.println("Longest Word: " + longest);
        
        System.out.print("Reversed Word-by-Word: ");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        System.out.println();
        
        sc.close();
    }
}