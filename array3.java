public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr1 = {3, 4, 5, 6, 7};
        
        int[] arr3 = new int[arr.length + arr1.length]; // Max possible size
        int index = 0; // Tracks number of uncommon elements added
        
        // Elements in arr not in arr1
        for (int i = 0; i < arr.length; i++) {
            if (!contains(arr1, arr[i])) {
                arr3[index] = arr[i];
                index++;
            }
        }

        // Elements in arr1 not in arr
        for (int i = 0; i < arr1.length; i++) {
            if (!contains(arr, arr1[i])) {
                arr3[index] = arr1[i];
                index++;
            }
        }

        // Print the result
        System.out.print("Uncommon elements: ");
        for (int i = 0; i < index; i++) {
            System.out.print(arr3[i] + " ");
        }
    }

    // Helper method to check if value exists in array
    public static boolean contains(int[] array, int value) {
        for (int j : array) {
            if (j == value) return true;
        }
        return false;
    }
}
