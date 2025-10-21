class Bank {
    double rateOfInterest() {
        return 0.0;
    }
}

class SBI extends Bank {
    double rateOfInterest() {
        return 6.5;
    }
}

class ICICI extends Bank {
    double rateOfInterest() {
        return 7.0;
    }
}

class HDFC extends Bank {
    double rateOfInterest() {
        return 7.5;
    }
}

public class BankDemo {
    public static void main(String[] args) {
        Bank b;

        b = new SBI();
        System.out.println("SBI Rate of Interest: " + b.rateOfInterest() + "%");

        b = new ICICI();
        System.out.println("ICICI Rate of Interest: " + b.rateOfInterest() + "%");

        b = new HDFC();
        System.out.println("HDFC Rate of Interest: " + b.rateOfInterest() + "%");
        System.out.println("ra2411033010119 atharv");
    }
}
