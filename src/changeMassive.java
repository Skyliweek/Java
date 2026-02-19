/*Задать целочисленный массив, состоящий из элементов 0 и
1. Например: [ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ]. С помощью цикла и
условия заменить 0 на 1, 1 на 0;*/

public class changeMassive {
    public static void main (String[] args){
        int [] tbl = {
            1, 0, 1, 1, 1, 1, 0, 0 ,0 ,1 , 0, 1, 0 ,0, 1};
        for(int i = 0/*тут мы пояснили с какой цифры ему начать, вместо i может быть любая буква*/; i < tbl.length; i++){
            if(tbl[i] == 0){
                tbl[i] = 1;
            }
            else {
                tbl[i]=0;
            }
            System.out.println(tbl[i]);
        }
    }
}
