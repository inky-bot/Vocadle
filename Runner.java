import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.imageio.*;
import java.util.*;
import java.io.*;

public class Runner {
   public static void main(String[] args){
      JOptionPane.showMessageDialog(null, 
         "Welcome to Vocadle, the game to accelerate your vocab!\n\n" +
         "1. Guess a five, six, or seven letter word and enter it (type one letter at a time).\n" +
         "2. The game will give feedback:\n" +
         "   - Green = Correct letter in the right spot.\n" +
         "   - Yellow = Correct letter in the wrong spot.\n" +
         "   - Gray = Letter is not in the word.\n" +
         "3. Use the feedback to make a new guess.\n" +
         "4. You have six tries to find the correct word.\n" +
         "5. After entering a word, its definition will pop up, so you can learn as you play!"
         );
      JFrame f = new MyFrame();
      
      
      
   
   }
}

class MyFrame extends JFrame {

   MyPanel panel;
   MyFrame() {
      
      panel = new MyPanel();
      
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      
      this.add(panel);
      this.pack();
      this.setLocationRelativeTo(null);
   
      this.setVisible(true);
      
      
   }
}

class MyPanel extends JPanel implements KeyListener{
   
   
   String len = JOptionPane.showInputDialog("Enter the length of the words you want! You have three options, 5, 6, or 7 letter words.");
   int wordlength;
      
   JButton theme;
   
   String key;
   
   Grid grid;
   String[][] letterMatrix;
   
   Boolean end = false;
   Boolean win;
   
   Boolean createGrid = false;
   
   RandomWordGenerator random = new RandomWordGenerator();
   String finalword;
   String definition;
   
   Graphics2D G;
   
   String a = "";
   
   Cell delete = null;
   Boolean deleteNeccesary = false;
   
   Stack<String> guessIn = new Stack<>(); 
   ArrayList<String> guesses = new ArrayList<>();
   
   
   int guessLocation = 0;
   int wordLocation = -1;
   
   MyPanel() {
      
      try {
         wordlength = Integer.parseInt(len);
         finalword = random.getRandomWord(wordlength);
         definition = random.getDefinition();
         if (wordlength < 5 || wordlength > 7){
            wordlength = 5;
            finalword = random.getRandomWord(5);
            definition = random.getDefinition();
         }
      }
      catch (Exception e) {
         wordlength = 5;
         finalword = random.getRandomWord(5);
         definition = random.getDefinition();
      }
   
   
      this.setPreferredSize(new Dimension(1000,1000));
      
      this.setFocusable(true);
      this.requestFocusInWindow();
      this.addKeyListener(this);
      
      grid = new Grid(6, wordlength);
      letterMatrix = new String[6][wordlength];
   }
      
   public void paint(Graphics g) {
      
      G = (Graphics2D) g;
      
      G.setColor(Color.BLACK);
      G.setFont(new Font("Palatino", Font.BOLD, 60));
      G.drawString("VOCADLE", 355, 70); 
      
      G.setStroke(new BasicStroke(6));

      G.setStroke(new BasicStroke(4));
      if ( ! createGrid ) {
         for (int j = 0; j < 6; j++){
            for (int i = 0; i < wordlength; i++){
               grid.insertCell(i, j, ((1000-(70 + (wordlength-1)*80))/2) + 80*i , 100 + 80*j, 70, 70, Color.BLACK);
            }
         }
         for (int j = 0; j < 6; j++){
            for (int i = 0; i < wordlength; i++){
               letterMatrix[j][i] = " ";
            }
         }
         createGrid = true;
         grid.drawGrid(G, wordlength);
      }
      
      
      for (int i=0; i < 6; i++) {
         for (int j=0; j < wordlength; j++) {
            grid.getCell(i,j).setChar(letterMatrix[i][j]);
         }
      }
      
      
      if (!a.equals("") && !a.equals("Backspace") && !a.equals("Enter")) {
         grid.getCell(guessLocation, wordLocation).setChar(a);
         grid.typeLetter(G, a, wordlength, guessLocation, wordLocation);
         letterMatrix[guessLocation][wordLocation] = a;
      }
      else if (a.equals("Backspace") && wordLocation > -1) {
         grid.removeLetter(G, guessLocation, wordLocation);
         guessIn.pop();
         letterMatrix[guessLocation][wordLocation] = " ";
         wordLocation--;
      
      }
      grid.drawGrid(G, wordlength);
   }
   
   public void keyPressed(KeyEvent e){
      String key = KeyEvent.getKeyText(e.getKeyCode());
      a = key;
      if (guessIn.size() == wordlength && a.equals("Backspace") && guessLocation < 6){
         repaint();
      }
      if (guessIn.size() < wordlength && guessLocation < 6){
         if (a.equals("Backspace")){
            
            repaint();
            
         }
         else if (a.length() == 1){
            guessIn.push(a);
            wordLocation++;
            repaint();
         }
      }
      if (a.equals("Enter") && guessIn.size() == wordlength && guessLocation < 6){
         wordLocation = -1;
         if (guessLocation < 6)
            guessLocation++;
            
         Map<String,Integer> letterCount = new HashMap<>();
         String str = "";
         while (guessIn.size() > 0){
            str = guessIn.pop() + str; 
                       
         }
         guesses.add(0, str);
         
            grid.checkLetter(G, finalword.toUpperCase(),guesses.get(0), guessLocation - 1);
            repaint();
                     
         if (guesses.get(0).equals(finalword.toUpperCase())) {
            end = true;
            win = true;
            JOptionPane.showMessageDialog(this, "Congrats! You guessed the word!\n\nDefinition: " + definition);
            SwingUtilities.getWindowAncestor(this).dispose();
            return;
         }
         
         
      } 
      if (guessLocation == 6) {
         end = true;
         win = false;
         JOptionPane.showMessageDialog(this, "Welp, you lost! The word you were trying to guess was " + finalword + " and its definition is " + definition.toLowerCase());
         SwingUtilities.getWindowAncestor(this).dispose();
      }
   }
   
   public void keyReleased(KeyEvent e){
      
   }
   
   public void keyTyped(KeyEvent e) {
   
   }

}