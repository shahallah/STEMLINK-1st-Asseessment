public class  CashOnDelivery extends Payment {
    String deliveryAddress;

   CashOnDelivery(double amount,String currency,String status,String deliveryAddress){
       super(amount,currency,status);
       this.deliveryAddress=deliveryAddress;
   }
@Override
   void processPayment(){
        System.out.println("Cash will be collected at deliveryAddress: "+deliveryAddress);
    }
@Override
    void markAsCompleted(){
       super.markAsCompleted();
    }
}
