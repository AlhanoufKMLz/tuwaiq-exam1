//Alhanouf Allazzam

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

//        1. Write a Java program that accept three numbers from the user and print
//        the largest number .
        System.out.println("-------------------");
        System.out.println("Q1");
        System.out.println("-------------------");

        System.out.print("Please enter the first number: ");
        double number1 = input.nextDouble();

        System.out.print("Please enter the second number: ");
        double number2 = input.nextDouble();

        System.out.print("Please enter the third number: ");
        double number3 = input.nextDouble();

        double largest = number1;

        if(number2 > largest){
            largest = number2;
        }
        if(number3 > largest){
            largest = number3;
        }

        System.out.print("The largest number is: " + largest);


//        2. Write a Java program that accept a String and a number from the user,
//        then print the character at the given index(the number) .
        System.out.println("\n\n-------------------");
        System.out.println("Q2");
        System.out.println("-------------------");

        System.out.print("Please enter the string: ");
        input.nextLine(); //clean the buffer
        String str = input.nextLine();

        System.out.print("Please enter the index number: ");
        int index = input.nextInt();

        if(index > str.length()-1){
            System.out.println("index out of bound.");
        } else{
            System.out.println("Character in the index " + index + " is " + str.charAt(index));
        }


//        3. Write a Java program that allows the user to enter numbers repeatedly
//        until they choose to stop, then displays the total sum of all entered
//        numbers.
        System.out.println("\n-------------------");
        System.out.println("Q3");
        System.out.println("-------------------");

        double totalSum = 0;

        while (true){
            System.out.print("Please enter a number or -999 to stop: ");
            double number = input.nextDouble();

            if(number == -999){
                break;
            }

            totalSum += number;
        }

        System.out.printf("The total sum of all entered numbers is: %.2f", totalSum);


//        4. Write a Java program to determine whether each number in a given
//        array is positive or negative.
        System.out.println("\n-------------------");
        System.out.println("Q4");
        System.out.println("-------------------");

        int[] array = {10, -21, 30, 31, -25};

        for(int i = 0; i < array.length; i++){
            if(array[i] >= 0) {
                System.out.println(array[i] + " is a positive number");
            } else {
                System.out.println(array[i] + " is a negative number");
            }
        }


//        5. Write a Java program to find the shortest word in a given array of strings
        System.out.println("\n-------------------");
        System.out.println("Q5");
        System.out.println("-------------------");

        String[] words = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

        String shortest = words[0];

        for (int i = 0; i < words.length; i++){
            if(words[i].length() < shortest.length()){
                shortest = words[i];
            }
        }

        System.out.println("The shortest word in the array is: " + shortest);
    }
}