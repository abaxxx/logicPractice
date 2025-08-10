package Arrays;

public class BinarySearchRec {
    static int search(int[] n, int ele, int left, int right) {
        int mid = left + (right - left) / 2;

        if (left > right) {
            return -1;
        } else if (n[mid] == ele) {
            return mid;
        } else if(n[mid] < ele) {
            return search(n, ele, mid + 1, right);
        } else if(n[mid] > ele) {
            return search(n, ele, left, mid - 1);
        } else {
            return -1;
        }
    }


    public static void main(String[] args) {
        int[] n = new int[]{1, 2, 3, 4, 5, 6, 7};
        System.out.println(search(n, 3, 0, n.length - 1));
    }
}
