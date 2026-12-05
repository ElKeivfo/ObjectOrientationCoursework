import java.io.*;
import java.util.*;

public class Game3{
  private static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

  public static void main(String[] args) throws Exception{
    System.out.print("Card (c) or Die (d) game? ");
    String ans=br.readLine();//user input
//card game
    if (ans.equals("c"))  {
      PlayCards new_card_game = new PlayCards();//object of PlayCards class
      new_card_game.cardGameWinner();//executes get winner method
    }
//die game
    else if(ans.equals("d")){
      PlayDie new_die_game = new PlayDie();//object of PlayDie class
      new_die_game.dieGameWinner();//executes get winner method
    }
    else{
      System.out.println("Input not understood");//if inappropriate input
    }


  }

}
