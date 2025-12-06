package io.github.javaasasecondlanguage.homework01.compressor;

import java.util.ArrayList;
import java.util.Arrays;

public class StringCompressor {
    /**
     * Given an array of characters, compress it using the following algorithm:
     * <p>
     * Begin with an empty string s.
     * For each group of consecutive repeating characters in chars:
     * If the group's length is 1, append the character to s.
     * Otherwise, append the character followed by the group's length.
     * Return a compressed string.
     * </p>
     * Follow up:
     * Could you solve it using only O(1) extra space?
     * </p>
     * Examples:
     * a -> a
     * aa -> a2
     * aaa -> a3
     * aaabb -> a3b2
     * "" -> ""
     * null -> Illegal argument
     * 234 sdf -> Illegal argument
     *
     * @param str nullable array of chars to compress
     *            str may contain illegal characters
     * @return a compressed array
     * @throws IllegalArgumentException if str is null
     * @throws IllegalArgumentException if any char is not in range 'a'..'z'
     */
    public char[] compress(char[] str) {
        if (str == null) {
            throw new IllegalArgumentException("str is null");
        }
        int n = str.length;
        int i = 0;
        int start;
        int cnt;
        int idxInsert = 0;
        while (i < n) {
            start = i;
            while (i < n && str[i] == str[start]) {
                if (!(str[i] >= 'a' && str[i] <= 'z')) {
                    throw new IllegalArgumentException("str contains illegal characters");
                }
                ++i;
            }
            str[idxInsert++] = str[start];
            cnt = i - start;
            if (cnt != 1) {
                String cntStr = String.valueOf(cnt);
                for (int j = 0; j < cntStr.length(); ++j) {
                    str[idxInsert] = cntStr.charAt(j);
                    ++idxInsert;
                }
            }

        }

        return Arrays.copyOf(str, idxInsert);
    }
}
