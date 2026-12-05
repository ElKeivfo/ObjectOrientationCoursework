public class Philosopher implements Runnable {
    // The forks on either side of this Philosopher and his/her philosopher number
    private Fork leftFork;
    private Fork rightFork;
    private int philosopherNumber;
    //Defined a static object in the Philosopher class for use in locking.
    //It is a syncronisation object
    //If it wasn't static, each instnce of the class would have a
    //different lock which doesn't guard anything
    private static Object syncObj = new Object();


    public Philosopher(Fork left, Fork right, int philNumber) {
        leftFork = left;
        rightFork = right;
        philosopherNumber=philNumber;
    }

	private void doAction(String action) throws InterruptedException {
        System.out.println("Philosopher number " + philosopherNumber + " time: " + System.nanoTime() + ": " + action);
        Thread.sleep(((int) (Math.random() * 100)));
    }

    public void run() {
        try {
              while (true) {

                // thinking
                  doAction("Thinking");
                  //Every thread is trying to execute the code below but it has
                  //to acquire the lock syncObj to run the code
                  //Ensures that one thread can access the code below at a given time

                  synchronized (syncObj){
                    // synchronized syncObj grabs the same lock regardless of which
                    //thread is running of the static object syncObj
                    //guarding the code below with a lock and both threads are using the same lock


                  synchronized (leftFork) {
                      leftFork.inUse=true;
                      doAction("Picking up left fork");
                      synchronized (rightFork) {
                        // eating
                          rightFork.inUse=true;
                          doAction("Picking up right fork");
                          doAction("Eating");
                          doAction("Putting down right fork");
                          rightFork.inUse=false;
                        }
                    // Back to thinking
                      doAction("Putting down left fork");
                      leftFork.inUse=false;
                    }
                  }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}
