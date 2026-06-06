public class StringUtils {
    
    public static String repeat(String s, int times) {
        String result = "";
        for (int i = 0; i < times; i++) {
            result += s;
        }
        return result;
    }

    public static String repeat(char c, int times) {
        String result = "";
        for (int i = 0; i < times; i++) {
            result += c;
        }
        return result;
    }

    public static String repeat(String s, int times, String separator) {
        String result = "";
        for (int i = 0; i < times; i++) {
            result += s;
            if (i < times - 1) {
                result += separator;
            }
        }
        return result;
    }

    public static boolean isPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equalsIgnoreCase(reversed);
    }

    public static void main(String[] args) {
        System.out.println(repeat("Java", 3));
        System.out.println(repeat('*', 5));
        System.out.println(repeat("Hi", 4, "-"));
        System.out.println(isPalindrome("madam"));
        System.out.println(isPalindrome("hello"));
    }
}