package p2;

public class LetterGame {
    public String keyString = "FRANZ JAGT IM KOMPLETT VERWAHRLOSTEN TAXI QUER DURCH BAYERN!",
            word = "";
    int[] b = new int[0]; // statt a heisst es b okay

    public void setWord(int[] a) {
        word = "";
        for (int i = 0; i < a.length; i++) {
            word += keyString.charAt(a[i]);
        }
        System.out.println(word);
    }

    public void setCode(String s) {
        b = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < keyString.length(); j++) {
                if (s.charAt(i) == keyString.charAt(j)) {

                    b[i] = j;
                    break;
                }
            }
        }

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
    }

}
