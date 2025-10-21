class BillingCounter {
    void generateBill(int item1, int item2) {
        int total = item1 + item2;
        System.out.println("Bill for 2 items: " + total);
    }

    void generateBill(int item1, int item2, int item3) {
        int total = item1 + item2 + item3;
        System.out.println("Bill for 3 items: " + total);
    }

    void generateBill(int item1, int item2, int item3, int item4) {
        int total = item1 + item2 + item3 + item4;
        System.out.println("Bill for 4 items: " + total);
    }
}

public class Shopping {
    public static void main(String[] args) {
        BillingCounter counter = new BillingCounter();
        counter.generateBill(1000, 2500);
        counter.generateBill(155, 320, 450);
        counter.generateBill(50, 75, 125, 200);
        System.out.println("shubham kashyap RA2411033010090");
    }
}
