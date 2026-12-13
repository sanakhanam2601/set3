public class Main {
    public static void main(String[] args) {
        int[] a = {3, 3, 4, 2, 3, 3, 3};
        int candidate = 0, count = 0;
        for (int x : a) {
            if (count == 0) { candidate = x; count = 1; }
            else if (x == candidate) count++;
            else count--;
        }
        count = 0;
        for (int x : a) if (x == candidate) count++;
        if (count > a.length / 2) System.out.println("Majority Element = " + candidate);
        else System.out.println("No Majority Element");
    }
}