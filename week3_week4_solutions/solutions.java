import java.util.Scanner;

class TriangleChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        int y = input.nextInt();
        int z = input.nextInt();
        int sumOfAngles = x + y + z;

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
            sum += (number % 10);
            number /= 10;
        }

        System.out.println("The sum of digit of number: " + origNumber + " = " + sum);
        input.close();
    }
}

class Problem1LeapYearMultipleIfElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();

        boolean isLeapYear;
        if (year < 1582) {
            System.out.println("Enter year >= 1582 for Gregorian calendar");
            input.close();
            return;
        }

        if (year % 400 == 0) {
            isLeapYear = true;
        } else if (year % 100 == 0) {
            isLeapYear = false;
        } else if (year % 4 == 0) {
            isLeapYear = true;
        } else {
            isLeapYear = false;
        }

        System.out.println("Year " + year + (isLeapYear ? " is a Leap Year" : " is not a Leap Year"));
        input.close();
    }
}

class Problem2LeapYearSingleCondition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("Enter year >= 1582 for Gregorian calendar");
            input.close();
            return;
        }

        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println("Year " + year + (isLeapYear ? " is a Leap Year" : " is not a Leap Year"));
        input.close();
    }
}

class Problem3GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double physics = input.nextDouble();
        double chemistry = input.nextDouble();
        double maths = input.nextDouble();

        double percentage = (physics + chemistry + maths) / 3.0;
        String grade;
        String remarks;

        if (percentage >= 90) {
            grade = "A+";
            remarks = "Excellent";
        } else if (percentage >= 80) {
            grade = "A";
            remarks = "Very Good";
        } else if (percentage >= 70) {
            grade = "B";
            remarks = "Good";
        } else if (percentage >= 60) {
            grade = "C";
            remarks = "Satisfactory";
        } else if (percentage >= 50) {
            grade = "D";
            remarks = "Needs Improvement";
        } else {
            grade = "F";
            remarks = "Fail";
        }

        System.out.printf("Average Mark = %.2f%%%n", percentage);
        System.out.println("Grade = " + grade);
        System.out.println("Remarks = " + remarks);
        input.close();
    }
}

class Problem4PrimeNumberCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 1) {
            System.out.println(number + " is not a prime number");
            input.close();
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        System.out.println(number + (isPrime ? " is a prime number" : " is not a prime number"));
        input.close();
    }
}

class Problem5ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int originalNumber = Math.abs(number);
        int temp = originalNumber;
        int sum = 0;

        while (temp != 0) {
            int digit = temp % 10;
            sum += digit * digit * digit;
            temp /= 10;
        }

        if (originalNumber == sum) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }
        input.close();
    }
}

class Problem6CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        int temp = Math.abs(number);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println("Number of digits = " + count);
        input.close();
    }
}

class Problem7BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weightKg = input.nextDouble();
        double heightCm = input.nextDouble();

        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);

        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.printf("BMI = %.2f kg/m^2, Status = %s%n", bmi, status);
        input.close();
    }
}

class Problem8HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        int temp = Math.abs(number);
        int sum = 0;
        while (temp != 0) {
            sum += (temp % 10);
            temp /= 10;
        }

        boolean isHarshad = (sum != 0 && Math.abs(number) % sum == 0);
        System.out.println(number + (isHarshad ? " is a Harshad Number" : " is not a Harshad Number"));
        input.close();
    }
}

class Problem9AbundantNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Input must be a positive integer");
            input.close();
            return;
        }

        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        System.out.println(number + (sum > number ? " is an Abundant Number" : " is not an Abundant Number"));
        input.close();
    }
}

class Problem10CalculatorSwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double first = input.nextDouble();
        String op = input.next();
        double second = input.nextDouble();

        switch (op) {
            case "+":
                System.out.println("Result = " + (first + second));
                break;
            case "-":
                System.out.println("Result = " + (first - second));
                break;
            case "*":
                System.out.println("Result = " + (first * second));
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Division by zero is not allowed");
                } else {
                    System.out.println("Result = " + (first / second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }
        input.close();
    }
}

class DayOfWeek {
    public static void main(String[] args) {
        int m;
        int d;
        int y;

        if (args.length >= 3) {
            m = Integer.parseInt(args[0]);
            d = Integer.parseInt(args[1]);
            y = Integer.parseInt(args[2]);
        } else {
            Scanner input = new Scanner(System.in);
            m = input.nextInt();
            d = input.nextInt();
            y = input.nextInt();
            input.close();
        }

        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int dayOfWeek = (d + x + (31 * m0) / 12) % 7;

        System.out.println(dayOfWeek);
    }
}
