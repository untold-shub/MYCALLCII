class Bank {
    double interestRate = 5.0;

    void displayRate() {
        System.out.println("Bank Interest Rate: " + interestRate + "%");
    }
}

class SBI extends Bank {
    double interestRate = 6.5;

    void displayRate() {
        // calling parent class method
        super.displayRate();

        // accessing parent class variable
        System.out.println("SBI Interest Rate: " + interestRate + "%");
        System.out.println("Parent Bank Interest Rate (via super): " + super.interestRate + "%");
    }
}

public class sbi {
    public static void main(String[] args) {
        SBI obj = new SBI();
        obj.displayRate();
    }
}
