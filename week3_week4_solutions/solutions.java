import java.util.Scanner;

class TriangleChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        int y = input.nextInt();
        int z = input.nextInt();
        int sumOfAngles = x + y + z;

        System.out.println("The given angles " + x + ", " + y + ", " + z + " add to " + sumOfAngles);
        if (sumOfAngles == 180) {
            System.out.println("The given angles are internal angles of a Triangle");
        } else {
            System.out.println("The given angles are not internal angles of a Triangle");
        }
        input.close();
    }
}

class SumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int origNumber = input.nextInt();
        int number = Math.abs(origNumber);
        int sum = 0;

        while (number != 0) {
            int digit = number % 10;
            sum += digit;
            number = number / 10;
        }

        System.out.println("The sum of digit of number: " + origNumber + " = " + sum);
        input.close();
    }
}

class Problem1DivisibleBy5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        boolean isDivisible = (number % 5 == 0);

        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        input.close();
    }
}

class Problem2FirstSmallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3);

        System.out.println("Is the first number the smallest? " + isFirstSmallest);
        input.close();
    }
}

class Problem3LargestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        boolean isFirstLargest = (number1 >= number2 && number1 >= number3);
        boolean isSecondLargest = (number2 >= number1 && number2 >= number3);
        boolean isThirdLargest = (number3 >= number1 && number3 >= number2);

        System.out.println("Is the first number the largest? " + isFirstLargest);
        System.out.println("Is the second number the largest? " + isSecondLargest);
        System.out.println("Is the third number the largest? " + isThirdLargest);
        input.close();
    }
}

class Problem4NaturalNumberSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number >= 1) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        input.close();
    }
}

class Problem5CanVote {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        input.close();
    }
}

class Problem6NumberSign {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
        input.close();
    }
}

class SpringSeason {
    public static void main(String[] args) {
        int month;
        int day;

        if (args.length >= 2) {
            month = Integer.parseInt(args[0]);
            day = Integer.parseInt(args[1]);
        } else {
            Scanner input = new Scanner(System.in);
            month = input.nextInt();
            day = input.nextInt();
            input.close();
        }

        boolean isSpring =
                (month == 3 && day >= 20) ||
                (month == 4) ||
                (month == 5) ||
                (month == 6 && day <= 20);

        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}

class Problem8CountdownWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter = input.nextInt();

        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
        input.close();
    }
}

class Problem9CountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter = input.nextInt();

        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }
        input.close();
    }
}

class Problem10SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        double value = input.nextDouble();

        while (value != 0.0) {
            total += value;
            value = input.nextDouble();
        }

        System.out.println("Total sum is " + total);
        input.close();
    }
}

class Problem11SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        while (true) {
            double value = input.nextDouble();
            if (value <= 0.0) {
                break;
            }
            total += value;
        }

        System.out.println("Total sum is " + total);
        input.close();
    }
}

class Problem12NaturalSumWhileCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("The number " + number + " is not a natural number");
            input.close();
            return;
        }

        int formulaSum = number * (number + 1) / 2;
        int loopSum = 0;
        int i = 1;
        while (i <= number) {
            loopSum += i;
            i++;
        }

        System.out.println("Sum using while loop = " + loopSum);
        System.out.println("Sum using formula = " + formulaSum);
        System.out.println("Both computations are same? " + (loopSum == formulaSum));
        input.close();
    }
}

class Problem13NaturalSumForCompare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("The number " + number + " is not a natural number");
            input.close();
            return;
        }

        int formulaSum = number * (number + 1) / 2;
        int loopSum = 0;
        for (int i = 1; i <= number; i++) {
            loopSum += i;
        }

        System.out.println("Sum using for loop = " + loopSum);
        System.out.println("Sum using formula = " + formulaSum);
        System.out.println("Both computations are same? " + (loopSum == formulaSum));
        input.close();
    }
}

class Problem14FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("The number " + number + " is not a natural number");
            input.close();
            return;
        }

        long factorial = 1;
        int i = 1;
        while (i <= number) {
            factorial *= i;
            i++;
        }

        System.out.println("Factorial of " + number + " is " + factorial);
        input.close();
    }
}

class Problem15FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("The number " + number + " is not a natural number");
            input.close();
            return;
        }

        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + number + " is " + factorial);
        input.close();
    }
}
