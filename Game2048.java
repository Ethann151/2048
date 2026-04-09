import java.util.*;

public class Game2048 {
   public static void main(String[] args) {
      Game2048 game = new Game2048();
      Board gameBoard = new Board(4, 4);
      Scanner scanner = new Scanner(System.in);
      gameBoard.setRandomBlock();
      System.out.println("\n\n\n\n\n\n\n\n\n\n-----------------------------\n| "+gameBoard.getBlockValue(0,0)+" | "+gameBoard.getBlockValue(1,0)+" | "+gameBoard.getBlockValue(2,0)+" | "+gameBoard.getBlockValue(3,0)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,1)+" | "+gameBoard.getBlockValue(1,1)+" | "+gameBoard.getBlockValue(2,1)+" | "+gameBoard.getBlockValue(3,1)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,2)+" | "+gameBoard.getBlockValue(1,2)+" | "+gameBoard.getBlockValue(2,2)+" | "+gameBoard.getBlockValue(3,2)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,3)+" | "+gameBoard.getBlockValue(1,3)+" | "+gameBoard.getBlockValue(2,3)+" | "+gameBoard.getBlockValue(3,3)+" |\n-----------------------------");
      while(gameBoard.active) {
         String input = scanner.next().toUpperCase();
         
         if(input.equals("W")) {
            gameBoard.moveBlocks("up");
         } else if(input.equals("A")) {
            gameBoard.moveBlocks("left");
         } else if(input.equals("S")) {
            gameBoard.moveBlocks("down");
         } else if(input.equals("D")) {
            gameBoard.moveBlocks("right");
         } gameBoard.setRandomBlock();
         if(gameBoard.active) {
            System.out.println("\n\n\n\n\n\n\n\n\n\n-----------------------------\n| "+gameBoard.getBlockValue(0,0)+" | "+gameBoard.getBlockValue(1,0)+" | "+gameBoard.getBlockValue(2,0)+" | "+gameBoard.getBlockValue(3,0)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,1)+" | "+gameBoard.getBlockValue(1,1)+" | "+gameBoard.getBlockValue(2,1)+" | "+gameBoard.getBlockValue(3,1)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,2)+" | "+gameBoard.getBlockValue(1,2)+" | "+gameBoard.getBlockValue(2,2)+" | "+gameBoard.getBlockValue(3,2)+" |\n-----------------------------\n| "+gameBoard.getBlockValue(0,3)+" | "+gameBoard.getBlockValue(1,3)+" | "+gameBoard.getBlockValue(2,3)+" | "+gameBoard.getBlockValue(3,3)+" |\n-----------------------------");
         }
         
      }
   }
}