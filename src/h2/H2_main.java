package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        /*
         * // Test Code:
         * int[] c = { 2, 7, 1, 9 };
         * int[] d = { 2, 7, 1, 9 };
         * int[] test = change(c, d, 3, 2);
         * for (int i = 0; i < test.length; i++) {
         * System.out.println("." + test[i]);
         * }
         * 
         */

    }

    public static int[] change(int[] a, int[] b, int start, int end) {
        /*
         * NATUERLICH HABE ICH DEN LETZTEN SATZ NICHT GELESEN UND ES HAUPTSAECHLICH OHNE
         * DIE METHODEN GEMACHT >:(
         * if (a != null && b != null) {
         * 
         * if (end > start) {
         * 
         * if (a.length == b.length) {
         * boolean b1 = true;
         * for (int i = 0; i < b.length; i++) {
         * if (a[i] != b[i]) {
         * b1 = false;
         * }
         * }
         * 
         * if (!b1) {
         * int[] c = new int[a.length];
         * for (int i = 0; i < a.length; i++) {
         * c[i] = a[i];
         * }
         * return c;
         * }
         * else {
         * Arrays.sort(a);
         * if (start <= a.length && end <= b.length) {
         * int[] c = new int[end-start];
         * for (int i = start; i < end; i++) {
         * c[i] = a[i];
         * }
         * return c;
         * }
         * }
         * } else {
         * int[] c = new int[a.length];
         * for (int i = 0; i < a.length; i++) {
         * c[i] = a[i];
         * }
         * return c;
         * }
         * 
         * }else if (end <= start) {
         * return new int[0];
         * }
         * 
         * }
         */
        if (a != null && b != null) {

            if (end > start) {
                if (Arrays.compare(a, b) != 0) {
                    return Arrays.copyOfRange(a, 0, a.length);
                } else {
                    Arrays.sort(a);
                    return Arrays.copyOfRange(a, start, end);
                }
            } else if (end <= start) {
                return new int[0];
            }
        }
        return new int[0];
    }
}
