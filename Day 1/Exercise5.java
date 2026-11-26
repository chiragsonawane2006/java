public class Exercise5 {
    public static void main(String[] args){

        //Store marks for five subjects, Calculate total and average using suitable data type
        int subject1 = 85;
        int subject2 = 90;
        int subject3 = 78;
        int subject4 = 92;
        int subject5 = 88;

        int total = subject1 + subject2 + subject3 + subject4 + subject5;
        double average = (double) total / 5;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);

    }
}
