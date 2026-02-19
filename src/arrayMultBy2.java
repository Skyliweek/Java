/*Задать массив [ 1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1 ]
пройти по нему циклом, и числа меньшие 6 умножить на 2; */
public class arrayMultBy2 {
    static void main(String[] args) {
        int[] mmm = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < mmm.length; i++) {
            if (mmm[i] < 6) {
                mmm[i] = mmm[i] * 2;
            } else {
                mmm[i] = mmm[i];
            }
            System.out.println(mmm[i]);
        }
    }
}
