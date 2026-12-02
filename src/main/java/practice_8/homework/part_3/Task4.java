package practice_8.homework.part_3;

import java.util.Arrays;
import java.util.List;

public class Task4 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("апельсин", "банан", "яблоко", "груша", "батон");

        String result = words.stream()
                .filter(s -> s.startsWith("б"))
                .findFirst()
                .orElse("не найдено");

        System.out.println(result);
    }
}
