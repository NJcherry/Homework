package practice_9.homework;

public class VolatileTask implements Runnable{
    volatile boolean stop = false;
    private long counter = 0;

    @Override
    public void run() {
        while(!stop) {
            counter++;
        }
        System.out.println("Значение счетчика: " + counter);
    }

    public void stop() {
        this.stop = true;
    }

    public static void main(String[] args) throws InterruptedException {
        VolatileTask task = new VolatileTask();
        Thread t1 = new Thread(task);
        t1.start();

        Thread.sleep(2000);

        task.stop();
        t1.join();
    }
}
