package com.vanitha;

import java.util.Scanner;

public class Emp {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of Employees : ");
        int num = sc.nextInt();

        for(int i=1;i<=num;i++) {
            System.out.println("Enter Employee id : ");
            int emp_id = sc.nextInt();

            System.out.println("Enter Employee name : ");
            String emp_name = sc.next();

            System.out.println("Enter Employee Salary : ");
            long emp_sal = sc.nextInt();

            System.out.println("The Employee id " +emp_id+ " with name " + emp_name+ " has salary of Rs." +emp_sal);
        }

    }
}
