import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.util.*;
import java.io.*;

public class Cell {
   private String letter;
   private int x;
   private int y;
   private int w;
   private int h;
   private Color colo;
   
   public Cell(String c, int xCord, int yCord, int width, int height, Color cl) {
      x = xCord;
      y = yCord;
      w = width;
      h = height;
      letter = c;
      colo = cl;
   }
   public String getChar() {
      return letter;
   }
   public void setChar(String c) {
      letter = c;
   }
   public void setColor(Color c) {
      colo = c;
   }
   public void drawCell(Graphics G) {
      if (letter.equals(" ")){
         G.setColor(new Color(238,238,238));
         G.fillRect(x, y, w, h);
      }
      G.setColor(colo);
      G.drawRect(x, y, w, h);
   }
   public void drawCell(Graphics G, int xCord, int yCord, int width, int height) {
      G.setColor(new Color(238,238,238));
      G.fillRect(x, y, w, h);
      G.setColor(colo);
      G.drawRect(x, y, w, h);
   }
   public void drawLetter(Graphics G) {
      G.setColor(colo);
      if (letter.equals("W")) {
         G.drawString(letter, x + 8, y + h - 15);
      } else
         G.drawString(letter, x + 13, y + h - 15);
      G.setColor(Color.BLACK);
   }
   public String toString() {
      return letter;
   }
   public void clearCell(Graphics G) {
      G.setColor(new Color(238,238,238));
      G.fillRect(x, y, w, h);
      G.setColor(Color.BLACK);
      drawCell(G);
   }
   public void drawBord(Graphics G, Color c) {
      G.setColor(c);
      G.drawRect(x, y, w, h);
      G.setColor(Color.BLACK);
   }
}