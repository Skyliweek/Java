/*Написать метод, принимающий на вход два аргумента: len
        и initialValue, и возвращающий одномерный массив типа int
        длиной len, каждая ячейка которого равна initialValue.*/

public class arrayLenInitialValue {
    public static void main(String[] args) {
        int len = 15;
        int initialValue = 61;
        int[] arr = new int[len];
        for (int i = 0; i < arr.length; i++){
            arr[i] = initialValue++;
            System.out.println(arr[i]);
        }
    }
}
