import java.util.*;

public class Block {
   private int[] startingValues = {2, 4};
   private int value;
   private int xValue;
   private int yValue;
   
   public Block(int x, int y) {
      xValue = x;
      yValue = y;
      value = startingValues[(int)(Math.random()*2)];
   }
   
   public int getXValue() {return xValue;}
   public int getYValue() {return yValue;}
   public int getBlockValue() {return value;}
   public void setBlockValue(int Value) {value = Value;}
}