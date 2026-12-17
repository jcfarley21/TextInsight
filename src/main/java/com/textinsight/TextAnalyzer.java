package com.textinsight;
import java.io.*;
import java.util.*;

public class TextAnalyzer {
    public static void main(String[] args) {
        String line;
        HashMap<String, Integer> wordFrequency = new HashMap<>();
        ArrayList<Map.Entry<String, Integer>> list = new ArrayList<>();
        StopWordFilter stopWordFilter = new StopWordFilter();

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader("data/sample.txt"))) {
            int lineCounter = 1;
            int wordCounter = 0;

            while (true) {
                //Read each line
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                lineCounter++;

                List<String> wordCollector = WordTokenizer.tokenize(line);

                //Loop through each word token
                for (String collector : wordCollector) {
                    //Only show word tokens in array that aren't empty (no spaces)
                    if (!collector.isEmpty()) {
                        wordCounter++;
                        //track the frequency of each word
                        if (wordFrequency.containsKey(collector)) {
                            wordFrequency.put(collector, wordFrequency.get(collector) + 1);
                        } else {
                            wordFrequency.put(collector, 1);
                        }

                    }
                }

            }

            //Add key and value to the ArrayList and sort the array (Max to Min)
            list.addAll(wordFrequency.entrySet());
            list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

            //Traverse the HashSet List and only show values greater than 1
            HashSet<String> stopWord = stopWordFilter.wordList();

            //Add frequent words to new Array
            ArrayList<Map.Entry<String, Integer>> frequentWords = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                    boolean isGreaterThan1 = list.get(i).getValue() > 1;

                    if (!stopWord.contains(list.get(i).getKey()) && isGreaterThan1) {
                        frequentWords.add(list.get(i));
                    }
            }

            //Traverse the new array of Frequent words and return the top 10
            System.out.println("--- Frequent Word Patterns ---");
            for (int i = 0; i < frequentWords.size(); i++) {
                if (i == 10) {
                    break;
                }
                System.out.println(frequentWords.get(i));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}
