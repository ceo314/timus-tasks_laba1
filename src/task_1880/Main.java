package task_1880;

import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        String inputFileName = "src/task_1880/input.txt";
        boolean oj = System.getProperty("ONLINE_JUDGE") != null;

        BufferedReader bufferedReader = oj ? new BufferedReader(new InputStreamReader(System.in)) :
                new BufferedReader(new FileReader(inputFileName));

        // Читаем размеры массивов
        int size1 = Integer.parseInt(bufferedReader.readLine());
        String[] array1 = bufferedReader.readLine().split(" ");
        int size2 = Integer.parseInt(bufferedReader.readLine());
        String[] array2 = bufferedReader.readLine().split(" ");
        int size3 = Integer.parseInt(bufferedReader.readLine());
        String[] array3 = bufferedReader.readLine().split(" ");

        // Преобразуем массивы в множества для быстрого поиска
        Set<String> set1 = new HashSet<>(Arrays.asList(array1));
        Set<String> set2 = new HashSet<>(Arrays.asList(array2));
        Set<String> set3 = new HashSet<>(Arrays.asList(array3));

        // Находим пересечение всех трех множеств
        int count = 0;
        for (String num : set1) {
            if (set2.contains(num) && set3.contains(num)) {
                count++;
            }
        }

        System.out.println(count);

        bufferedReader.close();
    }
}
