import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int[] arr = new int[5];
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());

            arr[i] = num;
            sum += num;
        }

        int avg = sum / 5;
        Arrays.sort(arr);
        int mid = arr[2];

        System.out.println(avg);
        System.out.println(mid);
    }
}