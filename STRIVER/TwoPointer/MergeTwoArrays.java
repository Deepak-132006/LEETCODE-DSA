package STRIVER.TwoPointer;

public class MergeTwoArrays {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = n - 1, j = m - 1, k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--; 
            }
            k--;
        }

        while ( j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }

        for (int num : nums1) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] nums1 = new int[] { 1, 2, 3, 0, 0, 0 };
        int m = 3;
        int[] nums2 = new int[] { 2, 5, 6 };
        int n = 3;
        new MergeTwoArrays().merge(nums1, m, nums2, n);
    }
}