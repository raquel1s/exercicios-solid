class PaymentResult {
    boolean success;
    String authCode;
}

interface PaymentGateway {
    PaymentResult charge(double amount);
}

class CreditCardGateway implements PaymentGateway{
    @Override
    public PaymentResult charge(double amount) {
        PaymentResult r = new PaymentResult();
        r.success = true;
        r.authCode = "AUTH-" + System.currentTimeMillis();
        return r;
    }
}



class FreeTrialGateway {

    boolean activateTrial(String userID) {
        return true;
    }
}

class Main7 {
    public static void main(String[] args) {
        PaymentGateway gateway = new CreditCardGateway();
        PaymentResult result = gateway.charge(100.0);

        if(result.success){
            System.out.println("Pagamento aprovado: " + result.authCode);
        }

        FreeTrialGateway trial = new FreeTrialGateway();
        if(trial.activateTrial("user")){
            System.out.println("Free trial ativado!");
        }
    }
}