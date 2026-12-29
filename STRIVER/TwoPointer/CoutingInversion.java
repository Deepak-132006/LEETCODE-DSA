package STRIVER.TwoPointer;

public class CoutingInversion {

    public long countInversions(int[] arr) {
        return mergeSort(arr, 0, arr.length - 1);
    }

    static long mergeSort(int[] arr, int left, int right) {
        if (left >= right) return 0;
        long inversions = 0;
        int mid = left + (right - left) / 2;
        inversions += mergeSort(arr, left, mid);
        inversions += mergeSort(arr, mid + 1, right);
        inversions += merge(arr, left, right, mid);

        return inversions;
    }

    static long merge(int[] arr, int left, int right, int mid) {
        long count = 0;
        int i = left;
        int j = mid + 1;
        int k = 0;
        int[] temp = new int[right - left + 1];

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                count += mid - i + 1;
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid) {
            temp[k++] = arr[i++];
        }
        while(j <= right) {
            temp[k++] = arr[j++];
        }

        for(int x = 0; x < temp.length; x++) {
            arr[left + x] = temp[x];  
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = { 10, 5, 2, 6, 1, 8, 3, -2 };
        System.out.println(new CoutingInversion().countInversions(arr));
    }
}
