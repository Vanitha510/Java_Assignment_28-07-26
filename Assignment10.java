package com.vanitha;

import java.util.Scanner;

public class Assignment10 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        //print numbers
        int i=10;
        while(i>=1){
            System.out.println(i);
            i--;
        }
        System.out.println();


        //pos,neg or zero
        System.out.println("Enter number to check pos, neg or zero : ");
        int num = sc.nextInt();

        if(num>0){
            System.out.println("The entered number is positive");
        }
        else if(num<0){
            System.out.println("The entered number is negative");
        }
        else{
            System.out.println("The entered number is zero");
        }

        System.out.println();


        //count_digits
        System.out.println("Enter number to count digits : ");
        int n = sc.nextInt();

        int count=0;
        while(n!=0){
            n=n/10;
            count++;
        }
        System.out.println("Number of digits in a given number = "+count);
        System.out.println();


        //Palindrome
        System.out.println("Enter number to check palindrome or not : ");
        int number = sc.nextInt();

        int temp = number;
        int rev=0;
        while(number!=0){
            int rem = number%10;
            rev = rev*10 + rem;
            number = number/10;
        }
        if(rev==temp){
            System.out.println("The given number is palindrome");
        }else{
            System.out.println("The given number is not palindrome");
        }
        System.out.println();


        //Fibonacci series
        System.out.println("Enter number to until which you want fibonacci series : ");
        int N = sc.nextInt();

        int a=0;
        int b=1;
        int j=3;
        int c;

        System.out.println(a);
        System.out.println(b);

        while(j<=N){
            c=a+b;
            a=b;
            b=c;
            System.out.println(c);
            j++;
        }

    }
}
