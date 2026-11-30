import java.util.Scanner;
public class main {
    //function
    public static double calculateaverage(int[]scores) {
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.length;

        

    }
//loop

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    System.out.println("How many courses are you offering");
    int count = input.nextInt();
    int[] scores = new int[count];
        
        for (int i = 0; i < count; i++) {
            System.out.print("Enter score" + (i+1) + ": ");
            scores[i] = input.nextInt();
        }
        double average=calculateaverage(scores);
        System.out.println("average : " + average);
        input.close();
    }
}
