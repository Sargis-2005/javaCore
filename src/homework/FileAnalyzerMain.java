package homework;

import java.io.IOException;

public class FileAnalyzerMain {
    static void main() throws IOException {
        FileAnalyzer fileAnalyzer = new FileAnalyzer();
      try {
          System.out.println(fileAnalyzer.readFile("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));

      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.countWords("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.countSymbol("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.countLines("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.countWordOccurrences("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt" , "java"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.findLongestWord("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.countCharacter("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt" , 'a'));
      }catch (IOException e){
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
      try {
          System.out.println(fileAnalyzer.findLongestLine("C:\\Users\\User\\IdeaProjects\\javaCore" +
                  "\\src\\homework\\employee1\\check.txt"));
      } catch (IOException e) {
          System.out.println("Սխալ տեղի ունեցավ ֆայլի հետ աշխատելիս: " + e.getMessage());
      }
    }


}
