public class DiningPhilosophers {

    public static void main(String[] args) throws Exception {

        final int problemSize=5;
        Fork leftFork;
        Fork rightFork;

        Philosopher[] philosophers = new Philosopher[problemSize];
        Fork[] forks = new Fork[problemSize];

        for (int i = 0; i < problemSize; i++) {
            forks[i] = new Fork();
        }

        for (int i = 0; i < problemSize; i++) {
            if(i ==1){//first philospher
              rightFork = forks[i];//right fork is acc left
              leftFork = forks[(i + 1) % problemSize];
              //left fork is acc right

            }
            else{
              rightFork = forks[(i + 1) % problemSize];
              leftFork = forks[i];
            }


            philosophers[i] = new Philosopher(leftFork, rightFork, i+1);

            Thread t = new Thread(philosophers[i]);
            t.start();
        }
    }
}
