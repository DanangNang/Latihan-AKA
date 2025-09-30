import java.util.Arrays;
import java.util.Random;

public class BinSearch {
    public static int binSearch(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x)return mid;
            else if (x < arr[mid]) high = mid - 1;
            else low = mid + 1;
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] sizes = {32, 1024, 32768};
        Random rand = new Random();
        
        System.out.println("Binary Search");
        System.out.println("-------------");
        
        for (int n : sizes) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = rand.nextInt(n * 10);
            }
            
            int x = arr[rand.nextInt(n)];
            
            Arrays.sort(arr);
            long start = System.nanoTime();
            binSearch(arr, x);
            long end = System.nanoTime();
            long time = end - start;
            
            System.out.println("n = " + n + ", Waktu = " + time + " ms");
        }
    }
}
