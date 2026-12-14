public class BinarySearch {
    public static int binarySearch(int arr[], int key) {
        int start = 0, end = arr.length - 1, midIdx;
        while (start <= end) {
            midIdx = (start + end) / 2;
            if (arr[midIdx] == key) {
                return midIdx;
            } else if (arr[midIdx] > key) {
                end = midIdx - 1;
            } else if (arr[midIdx] < key) {
                start = midIdx + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        System.out.println(binarySearch(arr, 1));
    }

}
