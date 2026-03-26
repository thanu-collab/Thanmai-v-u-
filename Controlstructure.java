import java.util.Scanner;

public class Controlstructure {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in)
        System.out.println("enter the first number");
        int a = sc.nextInt();
        System.out.println("enter the second number");
        int b = sc.nextInt();
        if(a>b)
             System.out.println("first number is larger");
    else    
             System.out.println("second number is bigger");   
    }
    
}
