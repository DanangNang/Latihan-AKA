import java.util.Random;
        
public class SeqSearch {
    public static int seqSearch(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] size = {32, 1024, 32768};
        Random ran = new Random();
        
        System.out.println("Sequential Search");
        System.out.println("-----------------");
        
        for (int n : size) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = ran.nextInt(n * 10);
            }
            
            int x = arr[ran.nextInt(n)];
            
            long start = System.nanoTime();
            seqSearch(arr, x);
            long end = System.nanoTime();
            long time = end - start;
            
            System.out.println("n = " + n + ", waktu = " + time + " ms");
        }
    }
}
