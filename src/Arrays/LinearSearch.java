package Arrays;

public class LinearSearch {
    static int search(int[] n, int ele) {
        int pos = -1;
        for (int i = 0; i < n.length; i++) {
            if (n[i] == ele) {
                pos = i;
            }
        }

        return pos;
    }


    public static void main(String[] args) {
        System.out.println(search(new int[]{1, 2, 3, 4, 5, 6, 7}, 7));
    }
}
