class MathUtility {
    public static int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Sum: " + MathUtility.add(5, 3));

        MathUtility obj = new MathUtility();
        System.out.println("Product: " + obj.multiply(5, 3));
    }
}


