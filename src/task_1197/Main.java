package task_1197;

import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        //считываем в переменную test количество тестов
        int test = in.nextInt(),x, y;
        char x1, y1;

        //в соответствии с количеством тестов перебираем каждую строку
        //цикл считывает строку
        for (int i = 0; i < test; i++) {
            String position = in.next();
            //получаем символ который считали
            x1 = position.charAt(0);
            y1 = position.charAt(1);

            x = (int) x1 - 96;
            y = (int) y1 - 48;

            out.println(getInts()[x - 1][y - 1]);
        }
        out.flush();
    }
    //метод возвращает значение, хранящееся в клетке шахматной доски
        public static int[][] getInts(){
            return new int[][]{
                    {2,3,4,4,4,4,3,2},
                    {3,4,6,6,6,6,4,3},
                    {4,6,8,8,8,8,6,4},
                    {4,6,8,8,8,8,6,4},
                    {4,6,8,8,8,8,6,4},
                    {4,6,8,8,8,8,6,4},
                    {3,4,6,6,6,6,4,3},
                    {2,3,4,4,4,4,3,2}
            };
        }
    }
