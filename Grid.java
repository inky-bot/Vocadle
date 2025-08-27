import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.util.*;
import java.io.*;

public class Grid {
   private Cell[][] matrix;
   private int length;
   
   public Grid (int r, int c) {
      length = c;
      matrix = new Cell[r][c];
   }
   public void insertCell(int xCord, int yCord, int x, int y, int w, int h, Color c) {
      matrix[yCord][xCord] = new Cell("", x, y, w, h, c);
   }
   public void setColor(Color c, int gLoc, int wLoc) {
      matrix[gLoc][wLoc].setColor(c);
   }
   public void drawGrid(Graphics G, int len) {
      for (int j = 0; j < 6; j++){
         for (int i = 0; i < len; i++){
            Cell temp = matrix[j][i];
            temp.drawCell(G);
            temp.drawLetter(G);
         }
      }
      //System.out.println(toString());
   }
   public void typeLetter(Graphics G, String letter, int len, int Guess, int StrLoc) {
      matrix[Guess][StrLoc].setChar(letter);
      matrix[Guess][StrLoc].drawLetter(G);
   }
   public void removeLetter(Graphics G , int Guess, int StrLoc) {
      matrix[Guess][StrLoc].setChar("");
      matrix[Guess][StrLoc].clearCell(G);
   }
   public void checkLetter(Graphics G,String finalWord, String guessWord, int guessLoc) {
      finalWord = finalWord.toUpperCase();
      guessWord = guessWord.toUpperCase();
      int length = finalWord.length();
    
      Map<Character, Integer> letterCount = new HashMap<>();
      for (int i = 0; i < length; i++) {
         char c = finalWord.charAt(i);
         if (letterCount.get(c) != null)
            letterCount.put(c, letterCount.get(c) + 1);
         else
            letterCount.put(c, 1);
      }
   
      for (int i = 0; i < length; i++) {
         if (guessWord.charAt(i) == finalWord.charAt(i)) {
            matrix[guessLoc][i].setColor(Color.GREEN);
            letterCount.put(guessWord.charAt(i), letterCount.get(guessWord.charAt(i)) - 1);
         }
      }
   
      for (int i = 0; i < length; i++) {
         if (guessWord.charAt(i) != finalWord.charAt(i)) {
            char guessChar = guessWord.charAt(i);
            if (letterCount.get(guessChar) != null && letterCount.get(guessChar) > 0) {
               matrix[guessLoc][i].setColor(Color.YELLOW);
               letterCount.put(guessChar, letterCount.get(guessChar) - 1);
            } else {
               matrix[guessLoc][i].setColor(new Color(128, 128, 128));
            }
         }
      }  
   }
   public Cell getCell(int guess, int letter) {
      return matrix[guess][letter];
   }
   public void drawSkeleton(Graphics G, int wordlength) {
      for (int j = 0; j < 6; j++){
         for (int i = 0; i < wordlength; i++){
            G.drawRect(((1000-(70 + (wordlength-1)*80))/2) + 80*i , 100 + 80*j, 70, 70);
         }
      }
   }
   public String toString() {
      String str = "";
      for ( int i = 0; i < 6; i++ ) {
         for ( int j = 0; j < length; j++) {
            str += matrix[i][j].getChar();
         }
         str += "\n";
      }
      return str;
   }
}