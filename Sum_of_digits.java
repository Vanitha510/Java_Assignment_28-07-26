package com.vanitha;

import java.util.Scanner;

public class Sum_of_digits {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        //sum of digits

        System.out.println("Enter a num to get sum of digits: ");
        int  num= sc.nextInt();
        int sum = 0;

        while(num!=0){
            sum+=num%10;
            num=num/10;
        }
        System.out.println("Sum of digits = "+sum);


    }
}
