package STRIVER.TwoPointer;

import java.util.Arrays;

public class ReversePairs {
    public int reversePairs(int[] nums) {

        if(nums.length < 2) return 0;

        int[] arr = Arrays.copyOf(nums, nums.length);

        return mergeSort(arr, 0, arr.length - 1);
    }

    public int mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int pairs = 0;
        
        pairs += mergeSort(arr, left, mid);
        pairs += mergeSort(arr, mid + 1, right);
        pairs += countPairs(arr, left, mid, right);
        merge(arr, left, mid, right);

        return pairs;
    }

    public int countPairs(int[] arr, int left, int mid, int right) {

        int pairs = 0;
        int rightPointer = mid + 1;

        for (int leftPointer = left; leftPointer <= mid; leftPointer++) {
            long leftValue = arr[leftPointer];
            while (rightPointer <= right && leftValue > 2L * arr[rightPointer]) {
                rightPointer++;
            }
            pairs += rightPointer - (mid + 1);
        }

        return pairs;
    }

    public void merge(int[] arr, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = 0;
        int[] temp = new int[right - left + 1];

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        for (int x = 0; x < temp.length; x++) {
            arr[x + left] = temp[x];
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[] { 2, 4, 3, 5, 1 };
        System.out.println(new ReversePairs().reversePairs(arr));
    }
}
