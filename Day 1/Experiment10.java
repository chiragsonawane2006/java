public class Experiment10 {
    public static void main(String[] args){

        //Simple Billing
        double price = 99.75;
        int quantity = 5;
        double taxRate = 0.18;

        double subTotal = price * quantity;
        double taxAmount = subTotal * taxRate;
        double finalBill = subTotal + taxAmount;

        System.out.println("Sub Total = " + subTotal);
        System.out.println("Tax Amount = " + taxAmount);
        System.out.println("Final Bill = " + finalBill); 

    }
    
}
