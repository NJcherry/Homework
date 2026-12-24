package practice_9.homework;

import java.util.ArrayList;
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

        int threadCount = 3;
        int elementsPerThread = numbers.size() / threadCount;
        int remainder = numbers.size() % threadCount;

        List<Thread> threads = new ArrayList<>();

        int nextStart = 0;

        for (int i = 0; i < threadCount; i++) {
            int start = nextStart;
            int end;
            if (i < remainder) {
                end = start + elementsPerThread + 1;
            } else {
                end = start + elementsPerThread;
            }

            Thread thread = new Thread(
                    () -> processor.processElements(numbers, start, end));

            threads.add(thread);
            thread.start();

            nextStart = end;
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Обработано элементов: " + processor.count);
        System.out.println("Сумма элементов: " + processor.sum);
    }
}
