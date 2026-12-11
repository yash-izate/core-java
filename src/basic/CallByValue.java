package basic;

public class CallByValue {

    static void callByValue(int x, int y) {
        x += 10;
        y += 10;
    }

    public static void main(String[] args) {
        int x = 4;
        int y = 5;

        System.out.println("x = " + x + ", " + "y = " + y );
        
        callByValue(x, y);
        
        System.out.println("x = " + x + ", " + "y = " + y );
    }
    
}
