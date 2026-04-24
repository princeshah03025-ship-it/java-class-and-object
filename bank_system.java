package OOP.Class_and_object;

import java.util.Scanner;

class bank {
    double balance = 50000;
    double diposit, withroll;
    Scanner sc = new Scanner(System.in);

    void diposit() {

        System.out.print("Enter diposit amount:");
        diposit = sc.nextDouble();
        balance = diposit + balance;

    }

    void withroll() {
        System.out.print("Enter withroll amount:");
        withroll = sc.nextDouble();
        if (withroll <= balance) {
            balance = balance - withroll;
        } else {
            System.out.println("Insificiance balance....");
        }

    }

    void display() {
        System.out.println("Bal Balance:" + balance);
    }
}

class bank_system {
    public static void main(String[] args) {
        bank f1 = new bank();
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("1.diposit ");
        System.out.println("2.withroll");

        do {
            System.out.print("Enter your choice:");
            a = sc.nextInt();
            if (a == 1) {
                f1.diposit();
                f1.display();
            } else if (a == 2) {
                f1.withroll();
                f1.diposit();
            } else {
                System.out.println("Enter vailid value");
            }
            System.out.println("again for press 1:");
            b = sc.nextInt();
        } while (b == 1);

    }
}
