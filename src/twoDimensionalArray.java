/*Создать квадратный двумерный целочисленный массив (количество строк и столбцов одинаковое),
и с помощью цикла(-ов) заполнить его диагональные элементы единицами
    (можно только одну из диагоналей, если обе сложно).
Определить элементы одной из диагоналей можно по следующему принципу:
индексы таких элементов равны, то есть [0][0], [1][1], [2][2], ..., [n][n];
Ctrl+alt+L - чтобы красиво было*/

public class twoDimensionalArray {
    public static void main(String[] args) {
        int counter = 1;
        int[][] arr = new
                int[7][7];
        for (int b = 0; b < 7; b++) {
            for (int a = 0; a < 7; a++) {
                arr[a][b] = counter;
                System.out.print(arr[a][b] + " ");
                counter++;
            }
            System.out.println();
        }
    }
}
/*public class twoDimensionalArray {
    public static void main(String[] args) {
        int counter = 1;
        int[][] arr = new int[15][15];

        // Заполняем обычным способом
        for (int a = 0; a < 15; a++) {
            for (int b = 0; b < 15; b++) {
                arr[a][b] = counter;
                counter++;
            }
        }

        // Выводим транспонированную матрицу
        for (int b = 0; b < 15; b++) {
            for (int a = 0; a < 15; a++) {
                System.out.print(arr[a][b] + " ");
            }
            System.out.println();
        }
    }
}*/