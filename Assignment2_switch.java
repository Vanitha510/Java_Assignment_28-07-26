package com.vanitha;

import java.util.Scanner;
import java.util.SortedMap;

public class Assignment2_switch {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your score : ");
        int score = sc.nextInt();

        switch ((Integer) score) {

            case Integer s when s>=90 -> System.out.println("Your are passed with Grade A");
            case Integer  s when s>=75 -> System.out.println("Your are passed with Grade B");
            case Integer s when s>=60 -> System.out.println("Your are passed with Grade C");
            default -> System.out.println("Sorry you are failed");

        }
    }
}
