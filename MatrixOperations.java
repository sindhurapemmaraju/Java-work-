public class MatrixOperations {
    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        int diagonalSum = 0;
        System.out.println("Matrix Elements & Row Sums:");
        
        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) {
                System.out.print(mat[i][j] + "\t");
                rowSum += mat[i][j];
                
                if (i == j) {
                    diagonalSum += mat[i][j];
                }
            }
            System.out.println("| Row Sum = " + rowSum);
        }
        
        System.out.println("\nDiagonal Sum = " + diagonalSum);
    }
}