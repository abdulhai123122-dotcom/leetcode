//#1226. The Dining Philosophers
import java.util.concurrent.locks.ReentrantLock;

class DiningPhilosophers {
    
    // There are 5 forks corresponding to the 5 positions
    private final ReentrantLock[] forks = new ReentrantLock[5];

    public DiningPhilosophers() {
        for (int i = 0; i < 5; i++) {
            forks[i] = new ReentrantLock();
        }
    }

    // call the run() method of any runnable to execute its code
    public void wantsToEat(int philosopher,
                           Runnable pickLeftFork,
                           Runnable pickRightFork,
                           Runnable eat,
                           Runnable putLeftFork,
                           Runnable putRightFork) throws InterruptedException {
        
        // Determine the fork IDs for the current philosopher
        int leftForkId = philosopher;
        int rightForkId = (philosopher + 1) % 5;
        
        // Break the asymmetry to prevent deadlock
        if (philosopher == 4) {
            // Philosopher 4 picks up the right fork first
            forks[rightForkId].lock();
            forks[leftForkId].lock();
        } else {
            // All other philosophers pick up the left fork first
            forks[leftForkId].lock();
            forks[rightForkId].lock();
        }
        
        try {
            // Execute actions in order: pick up forks, eat
            pickLeftFork.run();
            pickRightFork.run();
            eat.run();
            
            // Put down forks
            putLeftFork.run();
            putRightFork.run();
        } finally {
            // Always unlock the resources in the finally block
            forks[leftForkId].unlock();
            forks[rightForkId].unlock();
        }
    }
}