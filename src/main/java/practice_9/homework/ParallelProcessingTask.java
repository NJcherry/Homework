package practice_9.homework;

import java.util.List;

public class ParallelProcessingTask {
    private int count = 0;
    private int sum =0;

    public synchronized void addResult(int value) {
        count++;
        sum += value;
    }

    public void processElements(List<Integer> numbers, int start, int end) {
        for (int i = start; i < end; i++) {
            int value = numbers.get(i);
            System.out.println(Thread.currentThread().getName() + ": индекс = " + i + ", значение = " + value);
            addResult(value);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        ParallelProcessingTask processor = new ParallelProcessingTask();

        Thread t1 = new Thread(() -> processor.processElements(numbers, 0, 3));
        Thread t2 = new Thread(() -> processor.processElements(numbers, 3, 6));
        Thread t3 = new Thread(() -> processor.processElements(numbers, 6, 9));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Обработано элементов: " + processor.count);
        System.out.println("Сумма элементов: " + processor.sum);
    }
}
