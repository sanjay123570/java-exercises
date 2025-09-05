import java.util.Scanner;
class num{
    public static void main(String[] args) 
    {
        System.out.println("Enter a number");
        Scanner Scan=new Scanner(System.in);
        int num=Scan.nextInt();
        if(num%2==0)
        {
            System.out.println("even");
        }
        else
        {
            System.out.println("odd");
        }

    } 
}
