import java.util.Arrays;

public class RotateArray {
    static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Handles cases where k is greater than array length
        int[] temp = new int[n];
        
        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + k) % n];
        }
        
        System.arraycopy(temp, 0, arr, 0, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Original Array: " + Arrays.toString(arr));
        
        rotateLeft(arr, 2);
        System.out.println("Rotated Left by 2: " + Arrays.toString(arr));
    }
}