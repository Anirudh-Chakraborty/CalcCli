package org.example;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean start = true;

        double current = 0;
        double next = 0;

        char input = 'a';

        System.out.println("======= Welcome to Calculator =======");
        System.out.println("Enter a Number:");
        while (!sc.hasNextDouble()) {
            System.out.println("'Invalid',Please enter a Number:");
            sc.next();
        }
        //First Input Number
        current = sc.nextDouble();

        while (start) {

            System.out.println("Give Symbol");
            input = sc.next().charAt(0);
            if (input == 'q' || input == 'Q') {
                System.out.println("Current is" + current);
                start = false;
            } else {
                if (input == '+' || input == '-' || input == '*' || input == '/' || input == '%') {
                    System.out.println("Enter a Number:");
                    while (!sc.hasNextDouble()) {
                        System.out.println("'Invalid',Please enter a Number:");
                        sc.next();
                    }
                    next = sc.nextDouble();

                    switch (input) {

                        case '+':
                            current += next;
                            System.out.println("Current is: " + current);
                            break;

                        case '-':
                            current -= next;
                            System.out.println("Current is: " + current);
                            break;

                        case '*':
                            current *= next;
                            System.out.println("Current is: " + current);
                            break;

                        case '/':
                            current /= next;
                            System.out.println("Current is: " + current);
                            break;

                        case '%':
                            current %= next;
                            System.out.println("Current is: " + current);
                            break;

                        default:
                            System.out.println("Invalid Symbol");
                            break;
                    }


                }
                else  {
                    System.out.println("Invalid Symbol");
                }
            }
        }
    }
}