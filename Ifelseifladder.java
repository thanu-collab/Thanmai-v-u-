
import java.util.Scanner;


public class Ifelseifladder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks");
        int marks = sc.nextInt();
        if(marks>=95)
            System.out.println("Grade A");
        else if(marks>=85)
        System.out.println("Grade B");
        else if(marks>=75)
        System.out.println("Grade C");
        else 
        System.out.println("Fail");
    }
}
