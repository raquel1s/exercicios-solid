interface DiscountCalculator {

    double calc(double amount);
}

class BlackFriday implements DiscountCalculator{

    @Override
    public double calc(double amount) {
        return amount * 0.3;
    }
}

class Coupon10 implements DiscountCalculator{

    @Override
    public double calc(double amount) {
        return amount * 0.1;
    }
}

class Vip implements DiscountCalculator {

    @Override
    public double calc(double amount) {
        return amount * 0.2;
    }
}

class Main2 {
    public static void main(String[] args) {
        DiscountCalculator blackFriday = new BlackFriday();
        DiscountCalculator coupon10 = new Coupon10();
        DiscountCalculator vip = new Vip();

        double amount = 100;
        System.out.println("BlackFriday: " + blackFriday.calc(amount));
        System.out.println("Coupon10: " + coupon10.calc(amount));
        System.out.println("Vip: " + vip.calc(amount));
    }
}