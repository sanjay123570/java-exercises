
import java.util.Scanner;

class operators{
    public static void main(String[] args) {
        System.out.println("enter value1");
        Scanner value=new Scanner(System.in);
        int num1=value.nextInt();
        int num2 = value.nextInt();
        if(num1==num2)
        {
            System.out.println("equal");

        }
        else
       {
    System.out.println("not equal");
       }

      
    }
}