import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        CashOnDelivery c1=new CashOnDelivery(2500.00,"LKR","COMPLETED","7A,Subodarama Road,Dehiwala");
        BankTransfer b1=new BankTransfer(3400.00,"USD","COMPLETED","Amana Bank","09871221088","QCN00765");
        CreditCardPayment credit1=new CreditCardPayment(20000.00,"LKR","COMPLETED","567867890072","Zayn","08/09/2030",450000.00);
        DebitCardPayment debit1=new DebitCardPayment(4500.00,"USD","COMPLETED","448903225674","Melissa Phang","03/05/2028",78000.00);

        List<Payment> payments = new ArrayList<>();
        payments.add(c1);
        payments.add(b1);
        payments.add(credit1);
        payments.add(debit1);


        for (Payment p1 : payments) {
            p1.processPayment();
            p1.generateReceipt();
            p1.markAsCompleted();
            System.out.println();
        }



    }
}