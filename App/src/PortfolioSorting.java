import java.util.*;

class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    public String toString() {
        return name + ":" + returnRate + "% (vol=" + volatility + ")";
    }
}

public class PortfolioSorting {

    // ✅ MERGE SORT (Stable, Ascending by returnRate)
    public static void mergeSort(Asset[] arr, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(Asset[] arr, int left, int mid, int right) {
        Asset[] temp = new Asset[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            // Stable: <= ensures original order is preserved
            if (arr[i].returnRate <= arr[j].returnRate) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    // ✅ QUICK SORT (DESC returnRate + ASC volatility)
    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = medianOfThree(arr, low, high);
            swap(arr, pivotIndex, high);

            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        Asset pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compare(arr[j], pivot)) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    // Comparison logic:
    // returnRate DESC, volatility ASC
    private static boolean compare(Asset a, Asset b) {
        if (a.returnRate > b.returnRate) return true;
        if (a.returnRate == b.returnRate && a.volatility < b.volatility) return true;
        return false;
    }

    // ✅ Median-of-3 Pivot Selection
    private static int medianOfThree(Asset[] arr, int low, int high) {
        int mid = (low + high) / 2;

        Asset a = arr[low];
        Asset b = arr[mid];
        Asset c = arr[high];

        if ((a.returnRate > b.returnRate && a.returnRate < c.returnRate) ||
                (a.returnRate < b.returnRate && a.returnRate > c.returnRate))
            return low;

        else if ((b.returnRate > a.returnRate && b.returnRate < c.returnRate) ||
                (b.returnRate < a.returnRate && b.returnRate > c.returnRate))
            return mid;

        else
            return high;
    }

    // Utility swap
    private static void swap(Asset[] arr, int i, int j) {
        Asset temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Print helper
    private static void printArray(String msg, Asset[] arr) {
        System.out.println(msg);
        for (Asset a : arr) {
            System.out.println(a);
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Asset[] assets = {
                new Asset("AAPL", 12, 5),
                new Asset("TSLA", 8, 9),
                new Asset("GOOG", 15, 4),
                new Asset("MSFT", 12, 3)
        };

        // Copy arrays for separate sorting
        Asset[] mergeArray = Arrays.copyOf(assets, assets.length);
        Asset[] quickArray = Arrays.copyOf(assets, assets.length);

        // ✅ Merge Sort
        mergeSort(mergeArray, 0, mergeArray.length - 1);
        printArray("Merge Sort (Ascending by Return Rate):", mergeArray);

        // ✅ Quick Sort
        quickSort(quickArray, 0, quickArray.length - 1);
        printArray("Quick Sort (DESC Return + ASC Volatility):", quickArray);
    }
}