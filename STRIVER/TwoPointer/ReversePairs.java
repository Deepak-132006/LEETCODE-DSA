package STRIVER.TwoPointer;

public class ReversePairs {
    public int reversePairs(int[] nums) {
        int count = 0;
        int j = nums.length - 1;
        for (int i = 0; i < nums.length; i++) {

            if (i < j) {
                long cal = 2L * nums[j];
                if (nums[i] > cal) {
                    count++;
                }
                if (j > 0) {
                    j--;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 2, 4, 3, 5, 1 };
        System.out.println(new ReversePairs().reversePairs(nums));
    }
}
