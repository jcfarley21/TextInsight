# Text Insight (Java)

A small Java text analyzer. It reads a text file, breaks it into words, counts how often each word appears, filters out common stop words, and prints the most frequent words so you can see the main themes of the text at a glance.

## How it works

* `WordTokenizer`: splits each line of text into clean word tokens
* `StopWordFilter`: loads a list of common words (like "the" and "and") to ignore
* `TextAnalyzer`: reads `data/sample.txt` line by line, counts word frequency with a `HashMap`, sorts the results from most to least frequent, and prints the top 10 words that appear more than once

## Run it

1. Install a JDK and Maven.
2. Put the text you want to analyze in `data/sample.txt`.
3. Build and run with Maven, or run `TextAnalyzer` from your IDE.

## What I learned

* Using `HashMap`, `HashSet`, and `ArrayList` together to solve a real counting problem
* Reading files safely with try with resources
* Breaking a program into small classes that each do one job

## Ideas for next steps

* Add unit tests for the tokenizer and filter
* Accept the file name as a command line argument
* Add sentence level analysis
