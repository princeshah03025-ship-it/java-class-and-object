package OOP.Class_and_object;
import java.util.Scanner;
class bill{
    int units;
    double bill;
    Scanner sc=new Scanner(System.in);
    void input()
    {
        System.out.print("Enter your units used:");
        units=sc.nextInt();

    }
    void totalbill()
    {
        if(units<=100)
        {
            bill=units*5;
        }
        else if(units<=200)
        {
            bill=units*7;
        }
        else
        {
            bill=units*10;
        }
        System.out.print("Total bill is:"+bill);
    }
}

public class electricity_bill {
    public static void main(String[] args) {
        bill b1=new bill();
        b1.input();
        b1.totalbill();
    }
}
