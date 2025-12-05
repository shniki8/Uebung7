package p1;

public class P1_main {
    public static void main(String[] args) {
        Bruch bruch1 = new Bruch(5, 2);
        Bruch bruch2 = new Bruch(3, 4);
        System.out.println(bruch1);
        multFrac(5, 2, 3, 4);
        multFrac(bruch1, bruch2);
    }

    public static void multFrac(int z1, int n1, int z2, int n2) {
        int zF, nF = 0;
        zF = z1 * z2;
        nF = n1 * n2;
        System.out.println(zF + ":" + nF);
    }

    public static void multFrac(Bruch a, Bruch b) {
        int z, n = 0;
        z = a.z * b.z;
        n = a.n * b.n;
        System.out.println(z + ":" + n);

    }
}
