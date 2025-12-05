package p2;

public class P2_main {
    public static void main(String[] args) {
        LetterGame test = new LetterGame();
        int[] a = { 0, 1, 2, 43 };
        int[] b = { 6, 7, 23, 7 };
        int[] c = { 14, 2, 0, 0, 19, 19 };
        int[] d = { 9, 19, 32, 9 };
        test.setWord(a); // Jumpscare (TW)
        test.setWord(b);
        test.setWord(c);
        test.setCode("TEST");
        System.out.println();
        test.setWord(d);
    }
}
