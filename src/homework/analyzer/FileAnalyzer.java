package homework.analyzer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileAnalyzer {
    public String readFile(String path) throws IOException {
        String content = "";
        try (BufferedReader bw = new BufferedReader(new FileReader("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt"))) {
            String line;
            while ((line = bw.readLine()) != null) {
                content += line + "\n";

            }
            return content;

        }

    }

    public int countWords(String path) throws IOException {
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        if (text == null || text.isEmpty()) {
            return 0;
        }
        String[] words = text.split("\\s+");
        return words.length;

    }

    public int countSymbol(String path) throws IOException {
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        if (text == null || text.isEmpty()) {
            return -1;
        }
        char[] symbol = text.toCharArray();
        for (char c : symbol) {

        }
        return symbol.length;
    }

    public int countLines(String path) throws IOException {
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        if (text == null || text.isEmpty()) {
            return -1;
        }
        String[] line = text.split("\\n");
        return line.length;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        int count = 0;
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        String[] words = text.split("\\s+");
        for (String s : words) {
            if (word.equalsIgnoreCase(s)) {
                count++;
            }

        }
        return count;
    }
    public String findLongestWord(String path) throws IOException{
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        String[] words = text.split("\\s+");
        String longestWord = "";
        for (String word : words) {
            if (word.length()>longestWord.length()){
                longestWord =word;
        }

        }
        return longestWord;
    }
    public int countCharacter(String path, char c) throws IOException{
        int count = 0;
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        if (text==null || text.isEmpty()){
            return -1;
        }
        char[] symbol = text.toCharArray();
        for (char c1 : symbol) {
            if (c1==c){
                count++;
            }
        }
        return count;
    }
    public String findLongestLine(String path) throws IOException{
        String londestLine = "";
        String text = readFile("C:\\Users\\User\\IdeaProjects\\javaCore\\" +
                "src\\homework\\analyzer\\check.txt");
        if (text==null||text.isEmpty()){
            return null;
        }
        String[] line = text.split("\\r?\\n");
        for (String s : line) {
            if (s.length()>londestLine.length()){
                londestLine = s;
            }
        }
        return londestLine;
    }
}


