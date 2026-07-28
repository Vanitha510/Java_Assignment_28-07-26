package com.vanitha;

import java.util.Scanner;

public class Assignment4_switch {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Day (Monday,Tuesday,....) :");
        String day = sc.next();

        switch (day){

            case "Monday" -> System.out.println("Java");
            case "Teusday" -> System.out.println("Python");
            case "Wednesday" -> System.out.println("DBMS");
            case "Thursday" -> System.out.println("OS");
            case "Friday" -> System.out.println("Revision");
            case "Saturday" , "Sunday" -> System.out.println("Sleep");
            default -> System.out.println("Invalid day");

        }
    }
}
