import java.util.*;


public class Main {
    public static List<Integer> findPatternIndices(String txt, String pattern) {
        List<Integer> result = new ArrayList<>();

        if (txt == null || pattern == null || pattern.length() == 0 || pattern.length() > txt.length()) {
            return result;
        }

        int[] lps = buildLps(pattern);
        int i = 0;
        int j = 0;

        while (i < txt.length()) {
            if (txt.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                if (j == pattern.length()) {
                    result.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }

    private static int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String txt = sc.nextLine();
            String pattern = sc.nextLine();

            List<Integer> ans = findPatternIndices(txt, pattern);
            System.out.println(ans);
        }
    }
}