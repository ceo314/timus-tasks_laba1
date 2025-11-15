package task_1209;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < N; i++) {
            long Ki = scanner.nextLong();
            // Вычисляем значение для проверки: 8*Ki - 7
            long value = 8L * Ki - 7;
            // Извлекаем корень и проверяем, является ли он целым числом
            long root = (long) Math.sqrt(value);
            if (root * root == value) {
                result.append("1 ");
            } else {
                result.append("0 ");
            }
        }

        System.out.println(result.toString().trim());
    }
}
