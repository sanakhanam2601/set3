public class Main {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {2, 1}};
        int n = a.length;
        int[][] t = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) t[j][i] = a[i][j];

        System.out.println("Transpose:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.print(t[i][j] + " ");
            System.out.println();
        }
        boolean symmetric = true;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (a[i][j] != t[i][j]) symmetric = false;
        System.out.println("Symmetric: " + (symmetric ? "Yes" : "No"));
    }
}