import java.util.*;
import java.io.*;

public class Main {
    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int prize = 0;

        if (a == b && b == c) prize = 10000 + a * 1000;
        else if (a == b || a == c) prize = 1000 + a * 100;
        else if (b == c) prize = 1000 + b * 100;
        else prize = Math.max(a, Math.max(b, c)) * 100;

        bw.write(String.valueOf(prize));
        bw.flush();
        bw.close();
        br.close();
    }

    public static void main(String[] args) throws IOException {
        solution();
    }
}