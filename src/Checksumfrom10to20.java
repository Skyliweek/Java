/*Написать метод, принимающий на вход два целых числа и
проверяющий, что их сумма лежит в пределах от 10 до 20
(включительно), если да – вернуть true, в противном случае –
false*/
public static void main(String args[]){
    int a = 5;
    int b = 7;
    int sum = a+b;
    boolean result = (sum<=20 && sum >= 10);
    System.out.println(result);
}