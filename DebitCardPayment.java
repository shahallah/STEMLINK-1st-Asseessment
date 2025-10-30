public class  DebitCardPayment extends CardPayment {
    double availableBalance;

    DebitCardPayment(double amount,String currency,String status, String cardNumber,String cardHolderName,String expiryDate,double availableBalance){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate);
        this.availableBalance=availableBalance;
    }

    @Override
    void processPayment(){
        System.out.println("Debiting from account balance "+ availableBalance+"  for amount  "+amount);
    }

    void checkSufficientBalance(){
        System.out.println("Checking if balance covers amount");
    }

}
