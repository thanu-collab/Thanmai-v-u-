
import java.util.Scanner;



public class Nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age");
        int age = sc.nextInt();
        //int age=65;
        if(age>=18)
        {
            if(age>=65){
            System.out.println("Elligble to vote and avail gov fund"); 
         }
         else 
         System.out.println("elligible to vote but not to gov fund");
        }
        else
        System.out.println("not elligble to vote and gov fund");
    }
}