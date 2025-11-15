package org.example;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

public class Benchmark {

    private static final Random R = new SecureRandom();
    private static final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 ".toCharArray();

    public static void main(String[] args) {
        // sizes
        int smallN = 1_000;
        int mediumN = 100_000;
        int largeN = 1_000_000;

        // pattern lengths
        int smallPattern = 5;
        int mediumPattern = 20;
        int largePattern = 100;

        System.out.println("Rabin-Karp polynomial rolling hash benchmark");
        runCase("SMALL", smallN, smallPattern);
        runCase("MEDIUM", mediumN, mediumPattern);
        runCase("LARGE", largeN, largePattern);
        System.out.println("Done.");
    }

    private static void runCase(String label, int n, int patternLen) {
        System.out.printf("=== %s (text length=%d, pattern length=%d) ===%n", label, n, patternLen);

        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(ALPHABET[R.nextInt(ALPHABET.length)]);
        }
        String text = sb.toString();

        // choose a pattern and embed it a few times to ensure matches exist
        String pattern = randomPattern(patternLen);
        // embed pattern at some positions
        int embedCount = Math.max(1, Math.min(10, n / (patternLen + 10)));
        for (int k = 0; k < embedCount; k++) {
            int pos = Math.abs(R.nextInt()) % (n - patternLen + 1);
            StringBuilder t = new StringBuilder(text);
            t.replace(pos, pos + patternLen, pattern);
            text = t.toString();
        }

        long t0 = System.nanoTime();
        List<Integer> matches = RabinKarp.searchAll(text, pattern);
        long t1 = System.nanoTime();
        long ms = (t1 - t0) / 1_000_000;

        System.out.printf("Matches found: %d, Time: %d ms%n", matches.size(), ms);
        // Print first few matches for verification
        matches.stream().limit(10).forEach(i -> System.out.printf("  match at %d%n", i));
        System.out.println();
    }

    private static String randomPattern(int len) {
        StringBuilder p = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            p.append(ALPHABET[R.nextInt(ALPHABET.length)]);
        }
        return p.toString();
    }
}
