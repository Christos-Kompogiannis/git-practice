public class Calculator {

    public static void main(String[] args) {

        System.out.println(add(5, 3));

        System.out.println(sub(7, 4));
    }

    public static int add(int a, int b){
        return a + b;
    }

    public static int sub(int a, int b){
        return a - b;
    }

    public static int mul(int a, int b){
        return a * b;
    }

}
