package Arrays;

public class FactorialRecursion {

    static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else if (n == 1) {
            return 1;
        }
        return n * factorial(n-1);
    }


    public static void main(String[] args) {
        int n = 10;
        System.out.println(factorial(n));
    }
}