import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.util.*;
import java.io.*;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

public class RandomWordGenerator {
   private String lastWord;
   private String lastDefinition;

   public String getRandomWord(int wordsize) {
      File file;
      
      if (wordsize == 5) {
         file = new File("5letter.dat");
      } else if (wordsize == 6) {
         file = new File("6letter.dat");
      } else {
         file = new File("7letter.dat");
      }
       
      Map<String, String> wordMap = new HashMap<>();
      List<String> wordList = new ArrayList<>();
      
      try (Scanner scanner = new Scanner(file)) {
         while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            String[] parts = line.split(" - ", 2);
            
            if (parts.length == 2) {
               String word = parts[0].trim();
               String definition = parts[1].trim();
               wordMap.put(word, definition);
               wordList.add(word);
            }
         }
      } catch (FileNotFoundException e) {
         System.out.println("File not found: " + file.getName());
         return "";
      }
      
      if (wordList.isEmpty()) {
         return "";
      }
      
      Random random = new Random();
      lastWord = wordList.get(random.nextInt(wordList.size()));
      lastDefinition = wordMap.get(lastWord);
      
      return lastWord;
   }

   public String getDefinition() {
      return lastDefinition;
   }
}