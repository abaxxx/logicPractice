package Arrays;

// Type of interval search - Since we are splitting, worked on sorted arrays only.
public class BinarySearch {
    static int search(int[] n, int ele) {
        int left = 0;
        int right = n.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            // Sometimes mid = (left + (right - left)) / 2
            // Can be used when left or right values are very huge, like boundaries.
            if (n[mid] == ele) {
                return mid;
            } else if (n[mid] < ele) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        System.out.println(search(new int[]{1, 2, 3, 4, 5, 6, 7}, 8));
    }
}
