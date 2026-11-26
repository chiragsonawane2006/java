public class Exercise6 {
    public static void main(String[] args) {
        
        //Swap two integers value using a temperary variable
        //Before Swapping
        int x = 5;
        int y = 10;
        System.out.println("Before Swapping: x = " + x + ", y = " + y);
        
        //Swapping
        int temp = x;
        x = y;
        y = temp;
        
        //After Swapping
        System.out.println("After Swapping: x = " + x + ", y = " + y);
    }
    
}
