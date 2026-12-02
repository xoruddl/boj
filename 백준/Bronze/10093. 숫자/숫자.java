import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Integer.parseInt(st.nextToken());
        long b = Integer.parseInt(st.nextToken());

        if (a > b) {
            long t = a;
            a = b;
            b = t;
        }

        long ans = b - a - 1;
        if (ans == -1) {
            System.out.println(0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (long i = a + 1; i < b; i++) {
            sb.append(i).append(' ');
        }
        System.out.println(ans);
        System.out.println(sb);
    }
}