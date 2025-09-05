import java.util.Scanner;
class module{
    public static void main (String[]args)
{
    System.out.println("colour of the traffic light");
Scanner Scan=new Scanner(System.in);
String color=Scan.nextLine();
/*int subject2=Scan.nextInt();
int subject3=Scan.nextInt();
int subject4=Scan.nextInt();
int subject5=Scan.nextInt();
int total =subject1+subject2+subject3+subject4+subject5;
int average=total/5;*/
if(color.equals("red"))
{
     System.out.println("stop");
} 
    else if (color.equals("yellow"))
    {
    System.out.println("Get ready");
}
else if (color.equals("green"))
{
    System.out.println("go");
}


 
   
 }



/*if(num%3==0&&num%5==0)
{
    System.out.print("yes");
}
else
{
    System.out.println("no");
}*/


    }

