package task_1787;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int k = in.nextInt();
        int n = in.nextInt();
        int ostatok = 0;

        for (int i = 0; i < n; i++){
            int x = in.nextInt();
            ostatok = ostatok + x - k;
            if (ostatok < 0){
                ostatok =0;
            }
        }
        System.out.println(ostatok);
    }
}
