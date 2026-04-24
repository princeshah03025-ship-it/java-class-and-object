package OOP.Class_and_object;
import java.util.Scanner;
class student{
    int rollno,Standerd;
    String name,address;
    Scanner sc= new Scanner(System.in);
    void input()
    {
        System.out.println("STUDENT.........");
        System.out.print("Enter Name of student:");
        name=sc.nextLine();
        System.out.print("Enter Standerd:");
        Standerd=sc.nextInt();
        System.out.print("Enter rollno:");
        rollno=sc.nextInt();
        System.out.print("Enter address:");
        address=sc.nextLine();
    }
    void display()
    {
        System.out.println("Name:"+name);
        System.out.println("Standerd:"+Standerd);
        System.out.println("Roll-NO:"+rollno);
        System.out.println("Address:"+address);
    }

}
class teacher
{
    int id,std;
    String name,area,subject;
    Scanner sc=new Scanner(System.in);
    void input()
    {
        System.out.println("TEACHER.......");
        System.out.print("Enter Name:");
        name=sc.nextLine();
        System.out.print("Enter wich standerd teacher:");
        std=sc.nextInt();
        System.out.print("Enter teacher ID:");
        id=sc.nextInt();
        System.out.print("Enter home area:");
        area=sc.nextLine();
    }
    void display()
    {
        System.out.println("Nmae:"+name);
        System.out.println("ID:"+id);
        System.out.println("Standerd:"+std);
        System.out.println("Area:"+area);
    }
}
public class with_two_class {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        student s1=new student();
        teacher t1=new teacher();
        System.out.println("1.Student");
        System.out.println("2.Teacher");
        System.out.print("Enter your choice:");
        a=sc.nextInt();
        if(a==1)
        {
            s1.input();
            s1.display();
        }
        else if(a==2)
        {
            t1.input();
            t1.display();
        }
        else {
            System.out.println("Enter vailid value:");
        }
    }
}
