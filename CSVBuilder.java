public class CSVBuilder {
    static String buildCSV(String[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            sb.append(values[i]);
            // Only add a comma if it's not the final item
            if (i != values.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] data = {"Aarav", "25", "Bengaluru"};
        System.out.println("Generated CSV String:");
        System.out.println(buildCSV(data));
    }
}