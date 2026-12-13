public class Main {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
    public static void main(String[] args) {
        int a = 12, b = 18;
        int g = gcd(a, b);
        int l = (a == 0 || b == 0) ? 0 : Math.abs((a / g) * b);
        System.out.println("GCD = " + g);
        System.out.println("LCM = " + l);
    }
}