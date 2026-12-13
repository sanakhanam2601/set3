public class Main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] result = new int[a.length];
        int left = 1;
        for (int i = 0; i < a.length; i++) {
            result[i] = left;
            left *= a[i];
        }
        int right = 1;
        for (int i = a.length - 1; i >= 0; i--) {
            result[i] *= right;
            right *= a[i];
        }
        for (int x : result) System.out.print(x + " ");
    }
}