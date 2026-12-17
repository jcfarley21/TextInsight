package com.textinsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordTokenizer {

    private static final Pattern TOKEN_PATTERN = Pattern.compile(
            "[\\p{L}\\p{M}]+(?:['’][\\p{L}\\p{M}]+)*(?:[-‐‑][\\p{L}\\p{M}]+(?:['’][\\p{L}\\p{M}]+)*)*"
                    + "|\\p{N}+(?:[.,]\\p{N}+)*"
    );

    public static List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();

        Matcher matcher = TOKEN_PATTERN.matcher(text);

        while (matcher.find()) {
            tokens.add(matcher.group().toLowerCase(Locale.ROOT));
        }
        return tokens;
    }
}
