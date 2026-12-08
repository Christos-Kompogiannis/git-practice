public class Calculator {

    public static void main(String[] args) {

        System.out.println("Result = " + add(5, 3));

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

    public static int div(int a, int b){
        if (b == 0) return 0;
        return a / b;
    }

    public static int mod(int a, int b){
        return a % b;
    }

}
