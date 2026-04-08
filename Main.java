package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        //q1 Math
        math();

        //q2 Multiplication table to 10
        multiplicationTableTo10();

        //q3 Circle
        circle();

        //q4 Average
        average();

        //q5 Adds first two numbers and compare with third number
        addsFirstTwoNumbersAndCompareWithThirdNumber();

        //q6 Reverse a word
        reverseWord();

        //q7  Even or odd
        evenOdd();

        //q8 Converting from  Centigrade to Fahrenheit
        centigradeToFehrenheit();

        //q9 Character in the given index.
        characterInIndex();

        //q10  Rectangle.
        rectangle();

        //q11 Compare two numbers.
        numbersCompare();

        //q12  Converts seconds into xxH:xxM:xxS format
        secondsToTime();

        //q13 Comparison between four numbers
        fourNumbersComparison();

        //q14 Signed numbers
        signedNumbers();

        //q15 Enter numbers until user stops (Ends with -1)
        enterNumbersUntilUserStops();

        //q16 Integers reversed
        reverseInteger();

        //q17 Enter numbers until user stops, display the largest and smallest numbers entered.
        largestSmallestNumbers();

        //q18 Determine and print the number of times a character appears.
        numberCharacterAppears();
    }

    public static void numberCharacterAppears(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        System.out.println("\n Determine and print the number of times a character appears.  \n ");

        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Type a text: ");
            String txt3 = input.nextLine();
            if (txt3 == null || txt3.isEmpty()) {
                throw new Exception("Input cannot be empty!");
            }
            for (int i = 0; i < txt3.length(); i++) {
                System.out.print(txt3.charAt(i) + " ");
                if (txt3.charAt(i) == 'a' || txt3.charAt(i) == 'A') {
                    n5++;
                }
            }
            System.out.println("\n Number of a's: " + n5);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void largestSmallestNumbers(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Enter numbers until user stops, display the largest and smallest numbers entered.   \n ");


        try {
            char choice;
            int largest = 0, smallest = 0;
            boolean firstInput = true;

            do {


                System.out.println("Enter a number: ");
                n1 = input.nextInt();

                if (firstInput) {
                    largest = n1;
                    smallest = n1;
                    firstInput = false;
                }
                if (n1 > largest) {
                    largest = n1;
                }
                if (n1 < smallest) {
                    smallest = n1;
                }
                System.out.println("If you want to stop enter (N): ");
                choice = input.next().charAt(0);

            } while (choice != 'n' && choice != 'N');

            System.out.println("Large: " + largest + " Small: " + smallest);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void reverseInteger(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Integers reversed     \n ");

        try {
            System.out.println("Enter a number: ");
            n1 = input.nextInt();
            n2 = n1;
            int dig = 0;
            int count = 0;

            do {
                n2 = n2 / 10;
                count++;
            } while (n2 != 0);

            while (count != 0) {
                dig = n1 % 10;
                n3 = n3 * 10 + dig;
                n1 = n1 / 10;
                count--;
            }
            System.out.println(n3);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void enterNumbersUntilUserStops(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Enter numbers until user stops (Ends with -1)    \n ");

        try {
            int neg = 0, pos = 0, zero = 0;
            do {
                System.out.println("Enter a number:  (type: -1 to end the loop)");
                n1 = input.nextInt();

                if (n1 > 0) {
                    pos++;
                } else if (n1 == 0) {
                    zero++;
                } else if (n1 != -1) {
                    neg++;
                }
            } while (n1 != -1);
            System.out.println(pos + " positives");
            System.out.println(zero + " zeros");
            System.out.println(neg + " negatives");
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void signedNumbers(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Signed numbers  \n ");

        try {
            System.out.println("enter a number: ");
            n1 = input.nextInt();
            if (n1 > 0) {
                System.out.println("Number is positive.");
            } else if (n1 == 0) {
                System.out.println("Number is zero.");
            } else {
                System.out.println("Number is Negative.");
            }
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void fourNumbersComparison(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Comparison between four numbers   \n ");

        try {
            System.out.println("enter first number: ");
            n1 = input.nextInt();
            System.out.println("enter second number: ");
            n2 = input.nextInt();
            System.out.println("enter third number: ");
            n3 = input.nextInt();
            System.out.println("enter fourth number: ");
            n4 = input.nextInt();

            if (n1 == n2 && n2 == n3 && n3 == n4) {
                System.out.println("Numbers are equal!");
            } else System.out.println("Numbers are not equal!");
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void secondsToTime(){

        Scanner input = new Scanner(System.in);
        System.out.println("\n Converts seconds into xxH:xxM:xxS format    \n ");

        try {
            System.out.println("Enter time in seconds: ");
            int time = input.nextInt();
            if (time < 0) {
                throw new Exception("Time cannot be negative!");
            }
            int hours = time / 3600;
            int minutes = time / 60;
            int sec = time % 60;

            System.out.println(hours + ":" + minutes + ":" + sec);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void numbersCompare(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Compare two numbers.    \n ");

        try {
            System.out.println("Enter first number: ");
            n1 = input.nextInt();
            System.out.println("enter second number: ");
            n2 = input.nextInt();

            if (n1 > n2) {
                System.out.println(n1 + " > " + n2);
                System.out.println(n1 + " >= " + n2);
                System.out.println(n1 + " != " + n2);
            } else if (n1 < n2) {
                System.out.println(n1 + " < " + n2);
                System.out.println(n1 + " <= " + n2);
                System.out.println(n1 + " != " + n2);
            } else if (n1 == n2) {
                System.out.println(n1 + " = " + n2);
            }
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void rectangle(){

        try {
            Scanner input = new Scanner(System.in);
            System.out.println("\n Rectangle. \n ");

            System.out.println("Enter the Width: ");
            double wdth = input.nextDouble();
            System.out.println("Enter the Height: ");
            double hight = input.nextDouble();
            if (wdth < 0 || hight < 0) {
                throw new Exception("Width and/or Height cannot be negative!");
            }
            double a = wdth * hight;
            double per = 2 * (hight + wdth);

            System.out.println("Area is = " + a);
            System.out.println("Perimeter is = " + per);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void characterInIndex(){

        Scanner input = new Scanner(System.in);

        System.out.println("\n Character in the given index. \n ");


        try {
            System.out.println("Enter a string: ");
            String txt2 = input.nextLine();
            if (txt2 == null || txt2.isEmpty()) {
                throw new Exception("Input cannot be empty!");
            }
            System.out.println("Enter an index: ");
            int indx = input.nextInt();
            System.out.println(txt2.charAt(indx));

        }catch (StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void centigradeToFehrenheit(){

        Scanner input = new Scanner(System.in);
        System.out.println("\n Converting from  Centigrade to Fahrenheit \n ");


        try {
            System.out.println("Enter temperature in Centigrade:  ");
            double tem = input.nextDouble();
            double feh = (tem * 9 / 5) + 32;
            System.out.println("Temperature in Fahrenheit is: " + feh);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void evenOdd(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Even or odd \n ");

        try {
            System.out.println("Enter a number: ");
            n1 = input.nextInt();

            if (n1 == 0) {
                System.out.println("The number is zero.");
            } else if (n1 % 2 ==0) {
                System.out.println("The number is even.");
            } else System.out.println("The number is odd.");
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void reverseWord(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n Reverse a word \n ");

        try {
            System.out.println("Enter a word: ");
            String txt = sc.nextLine();
            if (txt == null || txt.isEmpty()) {
                throw new Exception("Input cannot be empty!");
            }
            String rev = "";
            for (int i = txt.length() - 1; i >= 0; i--) {
                rev += txt.charAt(i);
            }
            System.out.println(rev);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static void addsFirstTwoNumbersAndCompareWithThirdNumber(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Adds first two numbers and compare with third number \n ");


        try {
            System.out.println("Enter first number: ");
            n1 = input.nextInt();
            System.out.println("enter second number: ");
            n2 = input.nextInt();
            System.out.println("enter third number: ");
            n3 = input.nextInt();

            boolean res = false;

            if (n1 + n2 == n3) {
                res = true;
            }
            System.out.println("The result is: " + res);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void average(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Average \n ");

        try {
            System.out.println("Enter the count of numbers:  ");
            int count = input.nextInt();
            if (count < 0){
                throw new Exception("Count cannot be negative!");
            }
            int sum = 0;

            for (int i = 0; i < count; i++) {
                System.out.println("Enter an integer: ");
                n4 = input.nextInt();
                sum += n4;

            }
            double avg = (double) sum / count;
            System.out.println("The average is: " + avg);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void circle(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Circle \n ");

        try {
            System.out.println("Enter the radius: ");
            double r = input.nextDouble();
            if (r < 0){
                throw new Exception("Radius cannot be negative!");
            }
            double per = 2 * r * 3.14159265359;
            double a = (r * r) * 3.14159265359;
            System.out.println("Perimeter is = " + per);
            System.out.println("Area is = " + a);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void multiplicationTableTo10(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("\n Multiplication table to 10 \n ");


        try {
            System.out.println("Enter a number: ");
            n1 = input.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(n1 + " x " + i + " = " + n1 * i);
            }
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void math(){
        int n1=0, n2=0, n3=0, n4=0, n5=0;
        Scanner input = new Scanner(System.in);
        System.out.println("Math \n ");


        try {
            System.out.println("Enter first number: ");
            n1 = input.nextInt();
            System.out.println("enter second number: ");
            n2 = input.nextInt();

            int sum = 0, sub = 0, mul = 0, remind = 0;
            double div =0;

            sum = n1 + n2;
            sub = n1 - n2;
            mul = n1 * n2;
            div = n1 / n2;
            remind = n1 % n2;
            System.out.println(n1 + " + " + n2 + " = " + sum);
            System.out.println(n1 + " - " + n2 + " = " + sub);
            System.out.println(n1 + " x " + n2 + " = " + mul);
            System.out.println(n1 + " / " + n2 + " = " + div);
            System.out.println(n1 + " mod " + n2 + " = " + remind);
        }catch (InputMismatchException e){
            System.out.println("Only numbers are acceptable");
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

}