package practice_9.homework.two_threads_task;

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new TaskA());
        Thread t2 = new Thread(new TaskB());

        t1.start();
        t2.start();
    }
}
