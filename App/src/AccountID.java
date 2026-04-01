public class AccountID {

    static int linearSearch(String[] arr, String target) {
        int comparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                System.out.println("Found at index " + i + " in " + comparisons + " comparisons");
                return i;
            }
        }
        return -1;
    }

    static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1, comp = 0;

        while (low <= high) {
            comp++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                System.out.println("Binary found at " + mid + " in " + comp + " comparisons");
                return mid;
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else high = mid - 1;
        }
        return -1;
    }
}