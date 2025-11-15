package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RabinKarpTest {

    @Test
    public void testSimpleOccurrences() {
        String text = "ababcabcabababd";
        String pattern = "ababd";
        List<Integer> found = RabinKarp.searchAll(text, pattern);
        assertEquals(1, found.size());
        assertEquals(10, found.get(0));
    }

    @Test
    public void testMultipleOccurrences() {
        String text = "aaaaa";
        String pattern = "aa";
        List<Integer> found = RabinKarp.searchAll(text, pattern);
        // "aa" occurs at indexes 0,1,2,3
        assertEquals(4, found.size());
        assertEquals(List.of(0,1,2,3), found);
    }

    @Test
    public void testNoOccurrence() {
        String text = "abcdefg";
        String pattern = "hij";
        List<Integer> found = RabinKarp.searchAll(text, pattern);
        assertTrue(found.isEmpty());
    }

    @Test
    public void testLargeRandomStress() {
        // quick stress: medium length
        int n = 50_000;
        int m = 7;
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append((char)('a' + (i % 26)));
        }
        String text = sb.toString();
        String pattern = text.substring(1_000, 1_000 + m);
        long t0 = System.nanoTime();
        List<Integer> matches = RabinKarp.searchAll(text, pattern);
        long t1 = System.nanoTime();
        long ms = (t1 - t0) / 1_000_000;
        System.out.printf("Stress test: found %d matches in %d ms%n", matches.size(), ms);
        assertTrue(matches.size() > 0);
    }
}
