package OOP.Class_and_object;
import java.util.Scanner;
class student{
    String name;
    int rollno;
    double m1,m2,m3,total,percentage;
    Scanner sc=new Scanner(System.in);
    void input()
    {
        System.out.print("Enter name:");
        name=sc.nextLine();
        System.out.print("Enter rollno:");
        rollno=sc.nextInt();
        System.out.print("Enter subject 1 marks:");
        m1=sc.nextDouble();
        System.out.print("Enter subject 2 marks:");
        m2=sc.nextDouble();
        System.out.print("Enter subject 3 marks:");
        m3=sc.nextDouble();
    }
    void result()
    {
        total=m1+m2+m3;
        percentage=total/3;
        System.out.println("Total marks:"+total);
        System.out.println("Percentage:"+percentage);

    }

}
class student_management {
    public static void main(String[] args) {
        student s1=new student();
        s1.input();
        s1.result();
    }
}
