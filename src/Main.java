import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        Lab 1 enhanced
        System.out.println("\nLab 1 enhanced");

        Scanner scanner = new Scanner(System.in);


//        1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//        two numbers , takes two numbers as input
//        Test Data:
//        Input first number: 125
//        Input second number: 24
//        Expected Output :
//        125 + 24 = 149
//        125 - 24 = 101
//        125 x 24 = 3000
//        125 / 24 = 5
//        125 mod 24 = 5

        {
            printQuestion("Question 1");


            System.out.print("Input first number: ");
            int firstNumber = scanInt(scanner, 125);

            System.out.print("Input seconde number: ");
            int secondNumber = scanInt(scanner, 24);

            try {
                printMultiplicityTable(firstNumber, secondNumber);

            } catch (ArithmeticException e) {
                System.out.println(e.getMessage() + ". second number can't be zero");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }

//        2. Write a Java program that takes a number as input and prints its multiplication table up to
//        10.
//        Test Data:
//        Input a number: 8 Expected
//        Output :
//        8 x 1 = 8
//        8 x 2 = 16
//        8 x 3 = 24
//            ...
//        8 x 10 = 80

        {
            printQuestion("Question 2");

            System.out.print("Enter a number to see it's multiplication table: ");
            int userNumber = scanInt(scanner, 8);

            for (int i = 1; i <= 10; i++) {
                System.out.println(userNumber + " X " + i + " = " + (userNumber * i));
            }
        }

//        3. Write a Java program to print the area and perimeter of a circle.
//
//        Test Data:
//        Radius = 7.5
//        Expected Output
//        Perimeter is = 47.12388980384689
//        Area is = 176.71458676442586

        {
            printQuestion("Question 3");

            System.out.print("Enter Radius = ");
            double radius = scanDouble(scanner, 7.5);
            double perimeter = Math.PI * (2 * radius);
            double area = Math.PI * (radius * radius);

            System.out.println("Perimeter is = " + perimeter);
            System.out.println("Area is = " + area);
        }

//        4. Java program to find out the average of a set of integers
//        Enter the count of numbers:
//        5
//        Enter an integer:
//        3
//        Enter an integer:
//        8
//        Enter an integer:
//        6
//        Enter an integer:
//        7
//        Enter an integer:
//        2
//        The average is: 5.2

        {
            printQuestion("Question 4");

            System.out.print("Enter the count of numbers: ");
            int amountOfNumbers = scanInt(scanner, 4);

            int counter = 0;
            double total = 0;
            double userInput = 0;
            for (int i = 0; i < amountOfNumbers; i++) {
                System.out.print("Enter an integer: ");
                userInput = scanDouble(scanner, 0);

                total += userInput;
                counter++;

            }
            try {
                System.out.println("The average is: " + (total / counter));
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }

//        5. Write a Java program that accepts three integers as input, adds the first two integers
//        together, and then determines whether the sum is equal to the third integer.
//                Sample Output:
//        Input the first number :5
//        Input the second number:10
//        Input the third number :15
//        The result is:
//        true
//                --------
//        Input the first number :10
//        Input the second number:20
//        Input the third number :25
//        The result is:
//        false

        {
            printQuestion("Question 6");

            int userChoice;
            do {
                System.out.print("Enter the first number: ");
                int firstNumber = scanInt(scanner, 1);
                System.out.print("Enter the second number: ");
                int secondNumber = scanInt(scanner, 1);
                System.out.print("Enter the third number: ");
                int thirdNumber = scanInt(scanner, 1);

                System.out.println();
                System.out.println("The result is: " + ((firstNumber + secondNumber) == thirdNumber));

                System.out.print("\nPress 1 to continue or -1 to finish the program: ");
                userChoice = scanInt(scanner, 1);
            } while (userChoice != -1);
        }

        scanner.nextLine(); //

//        6. Write a Java program to reverse a word.
//        Sample Output:
//        Input a word:
//        dsaf
//        Reverse word:fasd

        {
            printQuestion("Question 6");

            System.out.print("Enter a word to reverse: ");
            String word = scanner.nextLine();
            printWordReversed(word);
        }

//        7 - Java program to check whether the given number is even or odd
//        Enter a number:
//        33
//        The number is Odd
//        Enter a number:
//        24
//        The number is Even

        {
            printQuestion("Question 7");

            int userNumber;
            do {
                System.out.print("Enter a number to see weather it is Odd or Even number or -1 to exit: ");
                userNumber = scanInt(scanner, 1);

                if (userNumber == -1) {
                    break;
                }

                if (userNumber % 2 == 0) {
                    System.out.println("The number is Even");
                } else {
                    System.out.println("The number is Odd");
                }

            } while (userNumber != -1);
        }

//        8 - Java program to convert the temperature in Centigrade to Fahrenheit
//        Enter temperature in Centigrade:
//        43
//        Temperature in Fahrenheit is:109.4

        {
            printQuestion("Question 8");

            System.out.print("Enter temperature in Centigrade: ");
            double centigrade = scanDouble(scanner, 1);
            double fahrenheit = (centigrade * ((double) 9 / 5)) + 32;
            System.out.println("Temperature in Fahrenheit is: " + fahrenheit);
        }

        scanner.nextLine();

//        9. Write a Java program that takes a string and a number from the user, then prints the
//        character in the given index.
//                Test Data:
//        Input a string:
//        Java Bootcamp
//        Input a number:
//        1
//        Expected Output:
//        a

        {
            printQuestion("Question 9");

            System.out.print("Input a string: ");
            String userString = scanner.nextLine();

            System.out.print("Input a number: ");
            int userNumber = scanInt(scanner, 0);
            try {
                printWordChar(userString, userNumber);

            } catch (StringIndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            }
        }

//        10. Write a Java program to print the area and perimeter of a rectangle.
//                Test Data:
//        Width = 5.5 Height = 8.5
//        Expected Output
//        Area is 5.6 * 8.5 = 47.60
//        Perimeter is 2 * (5.6 + 8.5) = 28.20

        {
            printQuestion("Question 10");

            System.out.print("Enter width = ");
            double width = scanDouble(scanner, 1);
            System.out.print("Enter height = ");
            double height = scanDouble(scanner, 1);
            double area = width * height;
            double perimeter = 2 * (width + height);

            System.out.println("Area is " + width + " * " + height + " = " + area);
            System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + perimeter);
        }


//        11. Write a Java program to compare two numbers.
//        Input Data:
//        Input first integer:
//        25
//        Input second integer:
//        39
//        Expected Output
//        25 != 39
//        25 < 39
//        25 <= 39

        {
            printQuestion("Question 11");

            System.out.print("Input first integer: ");
            int firstNumber = scanInt(scanner, 25);

            System.out.print("Input second integer: ");
            int secondNumber = scanInt(scanner, 39);

            if (firstNumber == secondNumber) {
                System.out.println(firstNumber + " == " + secondNumber);
            } else {
                System.out.println(firstNumber + " != " + secondNumber);
            }
            if (firstNumber > secondNumber) {
                System.out.println(firstNumber + " > " + secondNumber);
            } else {
                System.out.println(firstNumber + " < " + secondNumber);
            }
            if (firstNumber >= secondNumber) {
                System.out.println(firstNumber + " >= " + secondNumber);
            } else {
                System.out.println(firstNumber + " <= " + secondNumber);
            }
        }
//
//        12. Write a Java program to convert seconds to hours, minutes and seconds.
//        Sample Output:
//        Input seconds: 86399
//        23:59:59

        {
            printQuestion("Question 12");

            System.out.print("Input seconds: ");
            double seconds = scanInt(scanner, 86399);
            double hours = seconds / 3600.0;
            double minutes = (hours - Math.floor(seconds / 3600.0)) * 60.0;
            seconds = (minutes - Math.floor(minutes)) * 60;


            System.out.println((int) hours + ":" + (int) minutes + ":" + (int) seconds);
        }

//        13. Write a Java program that accepts four integers from the user and prints equal if all
//        four are equal, and not equal otherwise.
//                Sample Output:
//        Input first number: 25
//        Input second number: 37
//        Input third number: 45
//        Input fourth number: 23
//        Numbers are not equal!
//
        {
            printQuestion("Question 13");

            System.out.print("Input first number: ");
            int firstNumber = scanInt(scanner, 25);
            System.out.print("Input second number: ");
            int secondNumber = scanInt(scanner, 37);
            System.out.print("Input third number: ");
            int thirdNumber = scanInt(scanner, 45);
            System.out.print("Input fourth number: ");
            int fourthNumber = scanInt(scanner, 23);

            if (firstNumber == secondNumber &&
                    firstNumber == fourthNumber &&
                    secondNumber == thirdNumber
            ) {
                System.out.println("Numbers are equal");
            } else {
                System.out.println("Numbers are not equal!");
            }
        }

//        14. Write a Java program that reads an integer and check whether it is negative, zero, or
//        positive.
//                Test Data Input a number: 7
//                Expected Output : Number is positive

        {
            printQuestion("Question 14");

            System.out.print("Enter a number to check weather it is negative, zero or positive: ");
            int userNumber = scanInt(scanner, 7);
            if (userNumber > 0) {
                System.out.println("Number is positive");
            } else if (userNumber == 0) {
                System.out.println("Number is zero");
            } else {
                System.out.println("Number is negative");
            }
        }

//        15. Write a program to enter the numbers till the user wants and at the end it
//        should display the count of positive, negative and zeros entered(End loop use - 1,
//                Don’t count - 1).
//                Test data
//        1
//        3
//        0
//                - 2
//                - 4
//                - 1
//        2 positives
//        1 zero
//        2 negatives


        {
            printQuestion("Question 15");

            int userNumber;
            int positives = 0;
            int zeros = 0;
            int negatives = 0;


            do {
                System.out.print("Enter a numbers or -1 to exit: ");
                userNumber = scanInt(scanner, 1);

                if (userNumber == -1) {
                    break;
                }

                if (userNumber > 0) {
                    positives++;
                } else if (userNumber == 0) {
                    zeros++;
                } else {
                    negatives++;
                }

            } while (userNumber != -1);
            System.out.println(positives + " positives");
            System.out.println(zeros + " zeros");
            System.out.println(negatives + " negatives");
        }
        scanner.nextLine();

//        16 - Write a program that prompts the user to input an integer and then outputs the
//        number with the digits reversed.
//                For example,if the input is 12345, the output should be 54321.


        {
            printQuestion("Question 16");

            System.out.print("Enter a number: ");
            int number = scanInt(scanner, 12345);
            int upCounter = 1;

            int downCounter = 1;
            for (int i = 10; i < number; i *= 10) {
                downCounter = i;
            }

            int result = 0;
            int temp = 0;
            while (number >= 1) {

                temp = number / downCounter;
                result += (temp * upCounter);

                number -= (temp * downCounter);

                upCounter *= 10;
                downCounter /= 10;

            }
            System.out.println(result);
        }


//        17 - Write a program to enter the numbers till the user wants and at the end the
//        program should display the largest and smallest numbers entered.
//                enter the number : 4
//        enter the number : 5
//        enter the number : -1
//        enter the number : 9
//        the large number : 9
//        the small number : -1

        {
            printQuestion("Question 17");

            int userNumber;
            int largestNumber = -99999;
            int smallestNumber = 99999;


            do {
                System.out.print("Enter a number or 0 to exit: ");
                userNumber = scanInt(scanner, 1);

                if (userNumber == 0) {
                    break;
                }

                if (userNumber > largestNumber) {
                    largestNumber = userNumber;
                }
                if (userNumber < smallestNumber) {
                    smallestNumber = userNumber;
                }

            } while (userNumber != 0);
            System.out.println("The large number: " + largestNumber);
            System.out.println("The small number: " + smallestNumber);
        }

        scanner.nextLine();

//        18 - Determine and print the number of times the character ‘a’ appears in the input
//        entered by the user.
//        Enter String:
//        Java bootcamp
//        Output: Number of a's: 3

        {
            printQuestion("Question 18");

            System.out.print("Enter a String: ");
            String userString = scanner.nextLine();
            int aOccurrence = countCharOccurrence(userString, 'a');
            System.out.println("Number of a's: " + aOccurrence);
        }
    }

    private static int countCharOccurrence(String userString, char letter) {
        int counter = 0;
        for (int i = 0; i <= userString.length() - 1; i++) {
            if (userString.charAt(i) == letter) {
                counter++;
            }
        }
        return counter;
    }

    private static void printQuestion(String question) {
        System.out.println("--".repeat(10));
        System.out.println(question);
    }

    private static void printWordChar(String userString, int userNumber) throws StringIndexOutOfBoundsException {
        if (userNumber < userString.length()) {
            System.out.println(userString.charAt(userNumber));
        } else {
            throw new StringIndexOutOfBoundsException("invalid number input should be between 0-" + (userString.length() - 1));
        }
    }

    private static void printWordReversed(String word) {
        for (int i = word.length() - 1; i >= 0; i--) {
            System.out.print(word.charAt(i));
        }
        System.out.println();
    }

    private static double scanDouble(Scanner scanner, double defaultValue) {
        double number;
        try {
            number = scanner.nextDouble();
            return number;

        } catch (InputMismatchException e) {
            System.out.println("You must enter a number. returning " + defaultValue + ".");
            scanner.nextLine();
            return defaultValue;
        }
    }

    private static void printMultiplicityTable(int firstNumber, int secondNumber) throws ArithmeticException {
        System.out.println(firstNumber + " + " + secondNumber + " = " + (firstNumber + secondNumber));
        System.out.println(firstNumber + " - " + secondNumber + " = " + (firstNumber - secondNumber));
        System.out.println(firstNumber + " X " + secondNumber + " = " + (firstNumber * secondNumber));
        System.out.println(firstNumber + " / " + secondNumber + " = " + (firstNumber / secondNumber));
        System.out.println(firstNumber + " mod " + secondNumber + " = " + (firstNumber % secondNumber));
    }

    private static int scanInt(Scanner scanner, int defaultValue) {
        int number;
        try {
            number = scanner.nextInt();
            return number;

        } catch (InputMismatchException e) {
            System.out.println("You must enter a number. " + defaultValue + " is default.");
            scanner.nextLine();
            return defaultValue;
        }

    }
}