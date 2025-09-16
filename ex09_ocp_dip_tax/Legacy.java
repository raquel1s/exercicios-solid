class TaxCalculator {

    private TaxPolicy policy;

    public TaxCalculator(TaxPolicy policy) {
        this.policy = policy;
    }

    double calculate(double base) {
        return policy.calc(base);
    }
}

interface TaxPolicy {
    double calc(double base);
}

class TaxPolicyBR implements TaxPolicy{

    @Override
    public double calc(double base) {
        return base * 0.18 + base * 0.09;
    }
}

class TaxPolicyUS implements TaxPolicy{

    @Override
    public double calc(double base) {
        return base * 0.07;
    }
}

class TaxPolicyDE implements TaxPolicy{

    @Override
    public double calc(double base) {
        return base * 0.19;
    }
}

class Main9 {
    public static void main(String[] args) {
        TaxPolicy brTax = new TaxPolicyBR();
        TaxCalculator calcBR = new TaxCalculator(brTax);

        System.out.println("BR: " + calcBR.calculate(100));

        TaxPolicy deTax = new TaxPolicyDE();
        TaxCalculator calcDE = new TaxCalculator(deTax);

        System.out.println("DE: " + calcDE.calculate(100));
    }
}