public class Main {
    public static void main(String[] args) {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int r = A.length, c = B[0].length;
        if (A[0].length != B.length) {
            System.out.println("Multiplication not possible");
            return;
        }
        int[][] result = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                for (int k = 0; k < B.length; k++)
                    result[i][j] += A[i][k] * B[k][j];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) System.out.print(result[i][j] + " ");
            System.out.println();
        }
    }
}