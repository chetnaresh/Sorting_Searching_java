public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {10, 80, 60, 7, 23};

        for (int i = 0; i < arr.length; i++) {
            int min_index = i;

            // find the smallest element in the remaining array
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min_index]) {
                    min_index = j;
                }
            }

            // swap after inner loop finishes
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }

        // print sorted array
        for (int num : arr) {
            System.out.println(num);
        }
    }
}
