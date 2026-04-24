package OOP.Class_and_object;
import java.util.Scanner;
class interest{
    double p,r,t,i;
    Scanner sc=new Scanner(System.in);
    void input()
    {
        System.out.print("Enter principal amount:");
        p=sc.nextDouble();
        System.out.print("Enter rate of interest:");
        r=sc.nextDouble();
        System.out.print("Enter duration of time:");
        t=sc.nextDouble();
    }
    void result()
    {
        i=p*r*t/100;
        System.out.print("Simplr interest is:"+i);
    }
}
public class simple_interest {
    public static void main(String[] args) {
        interest i1=new interest();
        i1.input();
        i1.result();
    }
}
