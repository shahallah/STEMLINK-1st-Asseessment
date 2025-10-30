public class BankTransfer extends Payment {
        String bankName;
        String accountNumber;
        String referenceCode;

    BankTransfer(double amount,String currency,String status,String bankName,String accountNumber,String referenceCode){
            super(amount,currency,status);
            this.bankName=bankName;
            this.accountNumber  =accountNumber;
            this.referenceCode=referenceCode;
        }
    @Override
    void processPayment() {
            System.out.println("Initiating bank transfer to "+bankName+"using account" +accountNumber+" with reference" + referenceCode );
        }

    @Override
    void markAsCompleted(){
        super.markAsCompleted();
    }
}
