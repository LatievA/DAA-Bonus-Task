package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RabinKarp {

    // Large prime modulus for hashing (fits in signed 64-bit multiplication safely for our operations)
    private static final long MOD = 1_000_000_007L; // typical large prime
    private static final long BASE = 257L; // a base > alphabet size (byte range 0..255)

    private RabinKarp() { }

    /**
     * Find all starting indices where pattern occurs in text.
     *
     * @param text the text to search in (non-null)
     * @param pattern the pattern to search for (non-null)
     * @return list of starting indices (0-based). Empty if none found.
     */
    public static List<Integer> searchAll(String text, String pattern) {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(pattern, "pattern");

        int n = text.length();
        int m = pattern.length();
        List<Integer> result = new ArrayList<>();

        if (m == 0) {
            // Define: empty pattern occurs at every position (but we'll return none for clarity)
            return result;
        }
        if (m > n) {
            return result;
        }

        // Precompute base^m-1 modulo MOD
        long highestPower = 1;
        for (int i = 0; i < m - 1; i++) {
            highestPower = (highestPower * BASE) % MOD;
        }

        // Compute hash of pattern and initial window
        long patternHash = 0;
        long windowHash = 0;
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + charToLong(pattern.charAt(i))) % MOD;
            windowHash = (windowHash * BASE + charToLong(text.charAt(i))) % MOD;
        }

        // Slide window
        for (int i = 0; i <= n - m; i++) {
            if (patternHash == windowHash) {
                // Possible match; verify to avoid collision false positive
                if (text.regionMatches(i, pattern, 0, m)) {
                    result.add(i);
                }
            }
            if (i < n - m) {
                // remove leading char and add next char
                long leading = (charToLong(text.charAt(i)) * highestPower) % MOD;
                windowHash = (windowHash - leading) % MOD;
                if (windowHash < 0) windowHash += MOD;
                windowHash = (windowHash * BASE + charToLong(text.charAt(i + m))) % MOD;
            }
        }

        return result;
    }

    /**
     * Convert character to numeric value for hashing. We'll use UTF-16 char numeric value.
     */
    private static long charToLong(char c) {
        return (long) c;
    }
}
