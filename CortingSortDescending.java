public class CortingSortDescending {
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90, 5};
        System.out.println("Array sebelum sorting:");
        printArray(arr);

        countingSort(arr);

        System.out.println("Array setelah sorting (terbesar ke terkecil:)");
        printArray(arr);
    }
    
    public static void countingSort(int[] arr) {
        int max = getMax(arr);
        int min = getMin(arr);
        int range = max - min + 1;

        int[] count = new int[range];
        int[] output = new int[arr.length];

        //hitung frekuensi
        for (int num : arr) {
            count[num - min]++;
        }

        //akumulasi count untuk descending: mulai dari akhir
        for (int i = count.length - 2; i >= 0; i--) {
            count[i] += count[i + 1];
        }

        //bangun output array dari belakang untuk descending
        for (int i = arr.length - 1; i >= 0; i --) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }

        //salin kembali ke arr
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) if (num > max) max = num;
        return max;
    }

    public static int getMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) if (num < min) min = num;
        return min;
    }

    public static void printArray(int[] arr) {
        for (int num : arr){
            System.out.println(num + " ");
        }
        System.out.println();
    }
}