package Arrays;

public class FactorialIterative {
    static int factorial(int n) {
        for (int i = n - 1; i > 0; i--) {
            n = n * i;
        }
        return n;
    }


    public static void main(String[] args) {
        int n = 10;
        System.out.println(factorial(n));
    }
}
