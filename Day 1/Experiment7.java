public class Experiment7 {
    public static void main(String[] args){

        //Type Conversion
        int wholeNumber = 21;
        double wideValue = wholeNumber; // Implicit conversion from int to double

        double decimalNumber = 78.9;
        int narrowValue = (int) decimalNumber; // Explicit conversion from double to int
        System.out.println("Whole Number: " + wholeNumber);
        System.out.println("Wide Value: " + wideValue);
        System.out.println("Narrow Value: " + narrowValue);
    }
}
