package code_forces.question1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    /*
        Question 1
    */

    static final boolean firstLineContainsNumberOfTestCases = true;

    static void solve() throws Exception {
        int n = nextInt();
        int x = nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nextInt();
        }

        StringBuilder sb = new StringBuilder("-");

        long start = arr[0];

        for (int i = 1; i < n; i++) {
            long v = arr[i];
            if (start > v) {
                if (start <= v + x) {
                    sb.append("+");
                    v += x;
                } else if (start <= v * x) {
                    sb.append("*");
                    v *= x;
                } else {
                    println("-1");
                    return;
                }
            } else {
                sb.append("-");
            }

            start = v;
        }

        println(sb.toString());
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static StringTokenizer st;
    static StringBuilder out = new StringBuilder();
    static boolean newLine = false;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    static String nextLine() throws IOException {
        st = null;
        return br.readLine();
    }

    static void runTestCases() throws Exception {
        int numberOfTestCases = 1;

        if (firstLineContainsNumberOfTestCases) {
            numberOfTestCases = nextInt();
        }

        while (numberOfTestCases > 0) {
            solve();
            numberOfTestCases--;
        }
    }

    public static void main(String[] args) throws Exception {
        runTestCases();

        System.out.println(out);
    }

    public static String test(String input) throws Exception {
        st = new StringTokenizer(input);
        br = null;

        runTestCases();

        return out.toString();
    }

    static void print(char[] s) {
        print(new String(s));
    }

    static void print(Object obj) {
        if (newLine) {
            out.append('\n');
            newLine = false;
        }
        out.append(obj);
    }

    static void println(char[] s) {
        println(new String(s));
    }

    static void println(Object obj) {
        print(obj);
        newLine = true;
    }
}
