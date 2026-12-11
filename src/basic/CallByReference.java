package basic;

class Random {
    int x;
    int y;

    Random(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class CallByReference {

    static void callByReference(Random r) {
        r.x += 10;
        r.y += 10;
    }

    public static void main(String[] args) {
        Random r1 = new Random(4, 5);

        System.out.println("x = " + r1.x + ", " + "y = " + r1.y);

        callByReference(r1);

        System.out.println("x = " + r1.x + ", " + "y = " + r1.y);

    }
}
