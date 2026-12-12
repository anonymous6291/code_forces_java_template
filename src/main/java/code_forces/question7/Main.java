package code_forces.question7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    /*
        Question 7
    */

    static final boolean firstLineContainsNumberOfTestCases = true;

    static void solve() throws Exception {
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

        System.out.println(out);
    }

    public static void main(String[] args) throws Exception {
        runTestCases();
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
