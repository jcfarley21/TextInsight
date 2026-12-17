package com.textinsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;

public class StopWordFilter {

        private final HashSet<String> stopWords = new HashSet<>();
        private String line;

        public StopWordFilter() {
            line = null;
        }

        public HashSet<String> wordList() {
            try (BufferedReader bufferedReader = new BufferedReader(new FileReader("data/textinsight_stopwords.txt"))) {
                while (true) {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stopWords.add(line);
                }
                //System.out.println(stopWords);
                return stopWords;


            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

}
