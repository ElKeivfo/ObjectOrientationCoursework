import java.io.*;
import java.util.*;

public class PlayDie{
  private static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
  private static HashSet<Integer> numbersRolled=new HashSet<Integer>();

  public static HashSet<Integer> dieGame()throws Exception{

    for (int i=0; i<2; i++) {//2 die rolls
      System.out.println("Hit <RETURN> to roll the die");
      br.readLine();
      int dieRoll=(int)(Math.random() * 6) + 1;//random die roll between 1 and 6 inclusively

      System.out.println("You rolled " + dieRoll);
      numbersRolled.add(Integer.valueOf(dieRoll));//adds to numbersRolled
    }
    // Display the numbers rolled
    System.out.println("Numbers rolled: " + numbersRolled);
    return numbersRolled;//return hash set

  }

    public static void dieGameWinner() throws Exception{
      //calls dieGame method
      //if either rolls is 1, print winner

      if(dieGame().contains(String.valueOf(1))){
        System.out.println("You won!");
      }
      else{
        System.out.println("You lost!");

      }

  }



}
