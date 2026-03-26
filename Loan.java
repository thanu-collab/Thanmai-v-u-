import java.util.Scanner;

public class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        float sal;
        // System.out.println("Enter age:" + age + "Salary:" +sal);
        System.out.println("Enter age");
        age = sc.nextInt();
        System.out.println("Enter sal");
        sal = sc.nextInt();
        if(age>=21 && sal>=21000)
        System.out.println("Elligeble");
        else 
        System.out.println("Not Elligbel");
        sc.close();
    }
    
}
