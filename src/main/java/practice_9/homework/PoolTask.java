package practice_9.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PoolTask {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(4);

        List<Future<String>> results = new ArrayList<>();
        try {
        for (int i = 1; i <= 8; i++) {
            int testNumber = i;

            Future<String> result = executor.submit(() -> {
                Thread.sleep(2000);
                return "Тест №" + testNumber + " выполнен";
            });
            results.add(result);
        }

        for (Future<String> result : results) {
            System.out.println(result.get());
        }
        System.out.println("Все тесты завершены");
        } finally {
            executor.shutdown();
        }
    }
}
