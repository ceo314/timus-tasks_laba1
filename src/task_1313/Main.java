package task_1313;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int[][] matrix = new int[N][N];

        // Чтение квадратной матрицы
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Диагональная развертка матрицы
        StringBuilder output = new StringBuilder();
        for (int s = 0; s <= 2 * (N - 1); s++) {
            int start = Math.min(s, N - 1);
            int end = Math.max(0, s - (N - 1));
            for (int i = start; i >= end; i--) {
                int j = s - i;
                output.append(matrix[i][j]).append(" ");
            }
        }
        System.out.println(output.toString().trim());
    }
}
