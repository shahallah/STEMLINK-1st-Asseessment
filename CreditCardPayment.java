public class CreditCardPayment extends CardPayment {
    double creditLimit;

    CreditCardPayment(double amount,String currency,String status,String cardNumber,String cardHolderName,String expiryDate,double creditLimit){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate);
        this.creditLimit=creditLimit;
    }

    @Override
    void processPayment(){
        System.out.println("Charging credit card with limit"+ creditLimit+  "for amount" +amount);
    }

    void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }
}
