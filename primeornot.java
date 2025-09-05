import java.util.Scanner;
class prime{
    public static void main(String[]args){
        System.out.println("enter a number");
        Scanner Scan=new Scanner(System.in);
        int num=Scan.nextInt();
        //boolean num=false
        if(num%2!=0)
        {
            System.out.println("given number is  prime");
        }
        else{
            System.out.println("given number is not prime");

        }



    }
}