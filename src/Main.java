import java.util.Arrays;

void main() {

    int[] dataMerge = {34, 7, 23, 32, 5, 62, 23, 90};
    int[] dataCounting = {7, 3, 0, 7, 12, 5, 3, 9};

    System.out.println("==== MERGE SORT DESCENDING ====");
    System.out.println("Input  : " + Arrays.toString(dataMerge));
    int[] mergeSorted = mergeSortDescending(dataMerge);
    System.out.println("Output : " + Arrays.toString(mergeSorted));

    System.out.println("==== COUNTING SORT DESCENDING ====");
    System.out.println("Input  : " + Arrays.toString(dataCounting));
    int[] countingSorted = countingSortDescending(dataCounting);
    System.out.println("Output : " + Arrays.toString(countingSorted));
}

// ======================
// MERGE SORT (DESCENDING)
// ======================
private static int[] mergeSortDescending(int[] arr) {
    if (arr.length <= 1) {
        return Arrays.copyOf(arr, arr.length);
    }

    int mid = arr.length / 2;

    int[] left = Arrays.copyOfRange(arr, 0, mid);
    int[] right = Arrays.copyOfRange(arr, mid, arr.length);

    left = mergeSortDescending(left);
    right = mergeSortDescending(right);

    return mergeDescending(left, right);
}

// Menggabungkan dua array yang sudah terurut (descending)
private static int[] mergeDescending(int[] left, int[] right) {
    int[] result = new int[left.length + right.length];

    int i = 0; // pointer left
    int j = 0; // pointer right
    int k = 0; // pointer result

    while (i < left.length && j < right.length) {
        if (left[i] >= right[j]) {
            result[k++] = left[i++];
        } else {
            result[k++] = right[j++];
        }
    }

    while (i < left.length) {
        result[k++] = left[i++];
    }

    while (j < right.length) {
        result[k++] = right[j++];
    }

    return result;
}

// ============================
// COUNTING SORT (DESCENDING)
// ============================
public static int[] countingSortDescending(int[] arr) {
    if (arr.length == 0) return new int[0];

    // 1. Temukan nilai maksimum
    int max = arr[0];
    for (int v : arr) {
        if (v > max) max = v;
    }

    // 2. Array count untuk frekuensi
    int[] count = new int[max + 1];
    for (int v : arr) {
        count[v]++;
    }

    // 3. Bangun output dari terbesar ke terkecil
    int[] output = new int[arr.length];
    int idx = 0;

    for (int val = max; val >= 0; val--) {
        while (count[val] > 0) {
            output[idx++] = val;
            count[val]--;
        }
    }

    return output;
}
