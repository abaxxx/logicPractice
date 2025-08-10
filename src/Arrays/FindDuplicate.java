package Arrays;

public class FindDuplicate {
    // Don't use extra space or modify given array

    // Approach 1: Bruteforce approach : O(n2)
    // Approach 2: Hashing approach : TC O(n) and SC O(n)
    // Approach 3: XOR - Doesn't work with random numbers

    public static void main(String[] args) {
        System.out.println(1^4^3^2^4);
        System.out.println(1^4^3^2^3);
        System.out.println(1^4^3^2^5^5);
    }


}
