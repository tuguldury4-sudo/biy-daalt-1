import java.util.HashSet;
import java.util.Set;

// 3. Longest Nice Substring
// Divide and conquer: O(n^2) worst-case time and O(n) stack space
// for inputs restricted to the English alphabet.
class Task3 {
    static String longestNiceSubstring(String s) {
        return longestNice(s, 0, s.length());
    }

    private static String longestNice(String s, int start, int end) {
        if (end - start < 2) return "";

        Set<Character> chars = new HashSet<>();
        for (int i = start; i < end; i++) {
            chars.add(s.charAt(i));
        }

        for (int i = start; i < end; i++) {
            char c = s.charAt(i);
            if (!chars.contains(Character.toLowerCase(c))
                    || !chars.contains(Character.toUpperCase(c))) {
                // A nice substring cannot contain this character in this range.
                String left = longestNice(s, start, i);
                String right = longestNice(s, i + 1, end);
                return left.length() >= right.length() ? left : right;
            }
        }
        return s.substring(start, end);
    }

    public static void main(String[] args) {
        System.out.println(longestNiceSubstring("YazaAay")); // aAa
        System.out.println(longestNiceSubstring("dDzeE")); // dD
    }
}
