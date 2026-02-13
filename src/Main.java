public class Main {
    public static void main(String[] args) {
        String name = "KoLoBok";
        System.out.println(name);
        int age = 5;
        name = concatNamedAndAge(name, age);
        System.out.println(name);
        int resultMethod = sum(age, 30);
        System.out.println(resultMethod);
        sayHello("Евлампию исполнилось");
    }
    public static void sayHello(String name){
        //String result = concatNamedAndAge(name, 351);
        System.out.println(concatNamedAndAge(name, 351));
    }

    public static String concatNamedAndAge(String nameToConcat, int ageToConcat) {
        String result = nameToConcat + " " + ageToConcat;
        result = result.toLowerCase();
        return result;
    }

public static int sum(int a, int b){
        return a+b;
}
}