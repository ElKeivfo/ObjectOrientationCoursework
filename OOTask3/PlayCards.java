import java.io.*;
import java.util.*;

public class PlayCards{

  private static BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
  private static HashSet<String> cardsChosen=new HashSet<String>();

  //implement CardDeck

  public static HashSet<String> cardGame()throws Exception{

    // Let user select two cards from the pack
    CardDeck cd = new CardDeck();//card deck object instansaited
    System.out.println(cd.cardList);
    for (int i=0; i<2; i++) {
      System.out.println("Hit <RETURN> to choose a card");
      br.readLine();

      String newCard = cd.dealCard();//deals card using CardDeck program
      System.out.println("You chose " + newCard);
      cardsChosen.add(newCard);//adds to cardsChosen
    }

    System.out.println("Cards chosen: " + cardsChosen);
    System.out.println("Remaining cards: " + cd.cardList);

    return cardsChosen;//return hash set

  }

  public static void cardGameWinner() throws Exception{

    cardsChosen = cardGame();//calls cardGame method
    //if either cards in cardchosen are aces print winner
    if(cardsChosen.contains("AHrts") || cardsChosen.contains("ADmnds") ||
        cardsChosen.contains("ASpds") || cardsChosen.contains("AClbs")){
      System.out.println("You won!");
    }
    else{
      System.out.println("You lost!");

    }

  }

}
