package com.textinsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class SentenceAnalyzer {
    public static void main(String[] args) {
        String line;
        String[] collector;
        String regex = "[.?!]";
        ArrayList<String> sentenceCollector = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("data/sample.txt"))) {
            int lineCount = 0;
            while (true) {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }

                String lowerCase = line.toLowerCase();
                collector = lowerCase.split(regex);

                for (String sentence : collector) {
                    lineCount++;
                    System.out.println(lineCount + " " + sentence);
                    sentenceCollector.add(sentence);
                }
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
