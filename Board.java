public class Board {
   private Block[][] gameBoard;
   public boolean active = true;
   public int getNumRows() {return gameBoard.length;}
   public int getNumCols() {return gameBoard[0].length;}
   public Block getBlock(int row, int column) {return gameBoard[row][column];}
   public String getBlockValue(int row, int column) {
      if(gameBoard[row][column] == null) {
         return "    ";
      } else {
         if(String.valueOf(gameBoard[row][column].getBlockValue()).length() == 1) {
            return "  "+gameBoard[row][column].getBlockValue()+" ";
         } else if(String.valueOf(gameBoard[row][column].getBlockValue()).length() == 2) {
            return " "+gameBoard[row][column].getBlockValue()+" ";
         } else if(String.valueOf(gameBoard[row][column].getBlockValue()).length() == 3) {
            return " "+gameBoard[row][column].getBlockValue();
         } else {
            return ""+gameBoard[row][column].getBlockValue();
         }
      }
   }

   public void setBlock(int x, int y) {
      gameBoard[x][y] = new Block(x, y);
   }
   public void setRandomBlock() {
      boolean freeSpace = false;
      boolean gameOver = true;
      for(int i = 0; i < gameBoard.length; i++) {
         for(int k = 0; k < gameBoard[0].length; k++) {
            if(gameBoard[i][k] == null) {
               gameOver = false;
            }
         }
      }
      while(!gameOver && !freeSpace) {
         int x = (int)(gameBoard.length*Math.random());
         int y = (int)(gameBoard[0].length*Math.random());
         if(gameBoard[x][y] == null) {
            freeSpace = true;
            gameBoard[x][y] = new Block(x, y);
            //System.out.println("Block at "+x+", "+y);
         }
      }
      if(gameOver) {
         System.out.println("You lose!");
         active = false;
      }
   }
   
   public void moveBlocks(String direction) {
      boolean blockMoved = false;
      if(direction.equals("up")) {
         for(int i = 0; i < gameBoard.length; i++) {
            for(int k = 0; k < gameBoard[0].length; k++) {
               while(k != 0 && gameBoard[i][k] != null && (gameBoard[i][k-1] == null || gameBoard[i][k-1].getBlockValue() == gameBoard[i][k].getBlockValue())) {
                  if(gameBoard[i][k-1] != null && gameBoard[i][k-1].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                     gameBoard[i][k].setBlockValue(gameBoard[i][k].getBlockValue()*2);
                  }
                  gameBoard[i][k-1] = gameBoard[i][k];
                  gameBoard[i][k] = null;
                  k-=1;
                  blockMoved = true;
               }
               if(blockMoved && k > 0 && gameBoard[i][k-1].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                  gameBoard[i][k] = null;
                  gameBoard[i][k-1].setBlockValue(gameBoard[i][k-1].getBlockValue()*2);
               } blockMoved = false;
            }
         }
      } else if(direction.equals("right")) {
         for(int i = gameBoard.length-1; i >= 0; i--) {
            for(int k = gameBoard[0].length-1; k >= 0; k--) {
               while(i < gameBoard.length-1 && gameBoard[i][k] != null && (gameBoard[i+1][k] == null || gameBoard[i+1][k].getBlockValue() == gameBoard[i][k].getBlockValue())) {
                  if(gameBoard[i+1][k] != null && gameBoard[i+1][k].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                     gameBoard[i][k].setBlockValue(gameBoard[i][k].getBlockValue()*2);
                  }
                  gameBoard[i+1][k] = gameBoard[i][k];
                  gameBoard[i][k] = null;
                  i+=1;
                  blockMoved = true;
               }
               if(blockMoved && i < gameBoard.length-1 && gameBoard[i+1][k].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                  gameBoard[i][k] = null;
                  gameBoard[i+1][k].setBlockValue(gameBoard[i+1][k].getBlockValue()*2);
               } blockMoved = false;
            }
         }
      } else if(direction.equals("down")) {
         for(int i = gameBoard.length-1; i >= 0; i--) {
            for(int k = gameBoard[0].length-1; k >= 0; k--) {
               while(k < gameBoard[0].length-1 && gameBoard[i][k] != null && (gameBoard[i][k+1] == null || gameBoard[i][k+1].getBlockValue() == gameBoard[i][k].getBlockValue())) {
                  if(gameBoard[i][k+1] != null && gameBoard[i][k+1].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                     gameBoard[i][k].setBlockValue(gameBoard[i][k].getBlockValue()*2);
                  }
                  gameBoard[i][k+1] = gameBoard[i][k];
                  gameBoard[i][k] = null;
                  k+=1;
                  blockMoved = true;
               }
               if(blockMoved && k < gameBoard[0].length-1 && gameBoard[i][k+1].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                  gameBoard[i][k] = null;
                  gameBoard[i][k+1].setBlockValue(gameBoard[i][k+1].getBlockValue()*2);
               } blockMoved = false;
            }
         }
      } else if(direction.equals("left")) {
         for(int i = 0; i < gameBoard.length; i++) {
            for(int k = 0; k < gameBoard[0].length; k++) {
               while(i != 0 && gameBoard[i][k] != null && (gameBoard[i-1][k] == null || gameBoard[i-1][k].getBlockValue() == gameBoard[i][k].getBlockValue())) {
                  if(gameBoard[i-1][k] != null && gameBoard[i-1][k].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                     gameBoard[i][k].setBlockValue(gameBoard[i][k].getBlockValue()*2);
                  }
                  gameBoard[i-1][k] = gameBoard[i][k];
                  gameBoard[i][k] = null;
                  i-=1;
                  blockMoved = true;
               }
               if(blockMoved && i != 0 && gameBoard[i-1][k].getBlockValue() == gameBoard[i][k].getBlockValue()) {
                  gameBoard[i][k] = null;
                  gameBoard[i-1][k].setBlockValue(gameBoard[i-1][k].getBlockValue()*2);
               } blockMoved = false;
            }
         }
      } 
   }
   
   public Board(int rows, int columns) {
      gameBoard = new Block[rows][columns];
   }
   
}