public class CardDeckTest{
  public static void main(String[] args) {




    Thread[] threads = new Thread[10];
    CardDeck cd = new CardDeck();//Use CardDeck for an unsafe thread and ThreadSafeCardDeck for a safe

    for (int t = 0; t < 10; t++) {//make 10 threads of cd
      Thread thread = new Thread(() ->{
            cd.dealCard();//execute the function once
    });
    thread.start();//start thread
    threads[t] = thread;//adding to threads[]  at position t
  }

  try {
      for (Thread thread : threads) {
        thread.join();//join the threads after interleaving in unsafe thread
      }//all threads are joined up from being save in threads[]
  } catch (Throwable tr) {
    tr.printStackTrace();// prints the stack trace of the instance to system error
  }

  System.out.println(cd.sequenceNumber);// if it is threadsafe this number should be 10
  //every single time it is run
  //if it is not thread safe it will print values being 10 or less i.e. something different
  //like 8 or 9
}
}
