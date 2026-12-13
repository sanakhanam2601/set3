public class Main {
    static String expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return s.substring(l + 1, r);
    }
    public static void main(String[] args) {
        String s = "babad";
        String longest = "";
        for (int i = 0; i < s.length(); i++) {
            String a = expand(s, i, i);
            String b = expand(s, i, i + 1);
            if (a.length() > longest.length()) longest = a;
            if (b.length() > longest.length()) longest = b;
        }
        System.out.println("Longest Palindrome = " + longest);
    }
}