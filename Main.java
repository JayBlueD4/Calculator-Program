/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	    
	    System.out.print("\u001B[1mWelcome to Java Calculator! Whenever you wish to exit the program, type \"end\" instead of an operation. Fractions are not a valid \ninput. You can write angles in terms of π, but when doing so, please write them including the decimal points (e.g. 2.0 instead of 2). \nPlease specify which operation you'd like to carry out by writing the corresponding symbol shown below:\u001B[0m\n  \u2022 addition: + |subtraction: - |multiplication: * |division: /\n  \u2022 exponentiation: ^ |square root: √ |cube root: 3√ |logarithm: log |natural logarithm: loge\n  \u2022 sine: sin |cosine: cos |tangent: tan |cosecant: csc |secant: sec |cotangent: cot \n  \u2022 average: avg |factor: fac |inverse: inv |determine primeness: '");
	    
	    while (true) {
	        System.out.print("\n\nChoose operation: ");
	        String selectedOperation = input.next();
	    
	            switch (selectedOperation) {
	                case "+": 
	                    additionOperation(); break; 
	                case "-":
	                    subtractionOperation(); break;
	                case "*":
	                    multiplicationOperation(); break;
	                case "/":
	                    divisionOperation(); break;
	                case "^":
	                    exponentOperation(); break;
	                case "√": 
	                    squareRootOperation(); break;
	                case "3√":
	                    cubeRootOperation(); break;
	                case "log":
	                    log10Operation(); break;
	                case "loge":
	                    naturalLogOperation(); break;
	                case "sin":
	                    sineOperation(); break;
	                case "cos":
	                    cosineOperation(); break;
	                case "tan":
	                    tangentOperation(); break;
	                case "csc":
	                    cosecantOperation(); break;
	                case "sec":
	                    secantOperation(); break;
	                case "cot":
	                    cotangentOperation(); break;
	                case "avg":
	                    averageOperation(); break;
	                case "fac":
	                    factorOperation(); break;
	                case "inv":
	                    inverseOperation(); break;
	                case "'":
	                    checkIfPrime(); break;
	                case "end":
	                    System.out.println("\u001B[32m\u001B[1mProgram Terminatation: ended by user"); 
	                    System.exit(1); break;
	                default: System.out.print("\u001B[31m\u001B[1mError: invalid operation");
	                         System.exit(1);
	            }
	    }
	}
	
	
	public static void additionOperation() {
	    Scanner additionInput = new Scanner(System.in);
	    System.out.print("How many numbers do you want to add: ");
	    int numOfAddends = additionInput.nextInt();
	    if (numOfAddends == 0)
	        return;
	    
	    System.out.print("Enter the addends: ");
	    
	    double sum = 0;
	    for (int i = 1; i <= numOfAddends; i++) {
	        String nextAddend = additionInput.next();
	        checkIfNumber(nextAddend);
	        double nextAddendValue = Double.parseDouble(nextAddend);
	        sum = sum + nextAddendValue;
	    }
	    System.out.print("\u001B[1m\u001B[4mAns: " + sum + "\u001B[0m");
	}
	
	public static void subtractionOperation() {
	    Scanner subtractionInput = new Scanner(System.in);
	    System.out.print("How many numbers do you want to subtract: ");
	    int numOfSubtrahends = subtractionInput.nextInt();
	    if (numOfSubtrahends == 0)
	        return;
	        
	    System.out.print("Enter the minuend (the # you're subtracting from) followed by the subtrahends: ");
	    
	    String minuend = subtractionInput.next();
	    checkIfNumber(minuend);
	    double difference = Double.parseDouble(minuend);
	    for (int i = 1; i < numOfSubtrahends; i++) {
	        String nextSubtrahend = subtractionInput.next();
	        checkIfNumber(nextSubtrahend);
	        double nextSubtrahendValue = Double.parseDouble(nextSubtrahend);
	        difference = difference - nextSubtrahendValue;
	    }
	    System.out.print("\u001B[1m\u001B[4mAns: " + difference + "\u001B[0m");
	}
	
	public static void multiplicationOperation() {
	    Scanner multiplicationInput = new Scanner(System.in);
	    System.out.print("How many numbers do you want to multiply: ");
	    int numOfFactors = multiplicationInput.nextInt();
	    if (numOfFactors == 0)
	        return;
	        
	    System.out.print("Enter the factors: ");
	    
	    double product = 1;
	    for (int i = 1; i <= numOfFactors; i++) {
	        String nextFactor = multiplicationInput.next();
	        checkIfNumber(nextFactor);
	        double nextFactorValue = Double.parseDouble(nextFactor);
	        product = product * nextFactorValue;
	    }
	    System.out.print("\u001B[1m\u001B[4mAns: " + product + "\u001B[0m");
	}
	
	public static void divisionOperation() {
	    Scanner divisionInput = new Scanner(System.in);
	    System.out.print("How many numbers do you want to divide: ");
	    int numOfDivisors = divisionInput.nextInt();
	    if (numOfDivisors == 0)
	        return;
	        
	    System.out.print("Enter the dividend (the # being divided) followed by the divisors: ");
	    
	    String dividend = divisionInput.next();
	    checkIfNumber(dividend);
	    double quotient = Double.parseDouble(dividend);
	    for (int i = 1; i < numOfDivisors; i++) {
	        String nextDivisor = divisionInput.next();
	        checkIfNumber(nextDivisor);
	        double nextDivisorValue = Double.parseDouble(nextDivisor);
	        if (nextDivisorValue == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        quotient = quotient / nextDivisorValue;
	    }
	    System.out.print("\u001B[1m\u001B[4mAns: " + quotient + "\u001B[0m");
	}
	
	public static void exponentOperation() {
	    Scanner exponentInput = new Scanner(System.in);
	    System.out.print("Enter the base followed by the exponent: ");
	    String base = exponentInput.next(); String exponent = exponentInput.next();
	    checkIfNumber(base);
	    checkIfNumber(exponent);
	    
	    double baseValue = Double.parseDouble(base);
	    double exponentValue = Double.parseDouble(exponent);
	    
	    double answer = Math.pow(baseValue, exponentValue);
	    System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	}
	
	public static void squareRootOperation() {
	    Scanner rootInput = new Scanner(System.in);
	    System.out.print("Enter the radicand (the # inside the root): ");
	    String radicand = rootInput.next();
	    checkIfNumber(radicand);
	    double radicandValue = Double.parseDouble(radicand);
	    if (radicandValue < 0) {
	        System.out.print("\u001B[31m\u001B[1mError: can't have a negative radicand for square roots\u001B[0m");
	        System.exit(1);
	    }
	    double answer = Math.sqrt(radicandValue);
	    System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	}
	
	public static void cubeRootOperation() {
	    Scanner rootInput = new Scanner(System.in);
	    System.out.print("Enter the radicand (the # inside the root): ");
	    String radicand = rootInput.next();
	    checkIfNumber(radicand);
	    double radicandValue = Double.parseDouble(radicand);
	    
	    double answer = Math.cbrt(radicandValue);
	    System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	}
	
	public static void log10Operation() {
	    Scanner logInput = new Scanner(System.in);
	    System.out.print("Enter the argument (the # inside the log): ");
	    String argument = logInput.next();
	    checkIfNumber(argument);
	    double argumentValue = Double.parseDouble(argument);
	    
	    if (argumentValue < 0) {
	        System.out.print("\u001B[31m\u001B[1mError: can't have negative argument for logarithms\u001B[0m");
	        System.exit(1);
	    }
	    double answer = Math.log10(argumentValue);
	    System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	}
	
	public static void naturalLogOperation() {
	    Scanner logInput = new Scanner(System.in);
	    System.out.print("Enter the argument (the # inside the log): ");
	    String argument = logInput.next();
	    checkIfNumber(argument);
	    double argumentValue = Double.parseDouble(argument);
	    
	    if (argumentValue < 0) {
	        System.out.print("\u001B[31m\u001B[1mError: can't have negative argument for logarithms\u001B[0m");
	        System.exit(1);
	    }
	    double answer = Math.log(argumentValue);
	    System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	}
	
	public static void sineOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if (angleValue % Math.PI == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            answer = Math.sin(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if (angleValue % 180 == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.sin(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void cosineOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if ((angleValue + Math.PI / 2) % Math.PI == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            answer = Math.cos(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if ((angleValue + 90.0) % 180.0 == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.cos(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void tangentOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if (angleValue % Math.PI == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            answer = Math.tan(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if (angleValue % 180 == 0) {
	            answer = 0;
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.tan(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void cosecantOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if (angleValue % Math.PI == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            answer = Math.asin(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if (angleValue % 180 == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.asin(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void secantOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if ((angleValue) % Math.PI / 2 == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            answer = Math.acos(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if ((angleValue + 90.0) % 180.0 == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.acos(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void cotangentOperation() {
	    Scanner angleInput = new Scanner(System.in);
	    System.out.print("Enter angle: ");
	    String angle = angleInput.next(); double answer = 0, angleValue = 0; double angleNumBeforePI = 0;
	    checkIfNumber(angle);
	    
	    if (angle.contains("π")) {
	        if (angle.length() == 1)
	            angleValue = Math.PI;
	        else {
	            angleNumBeforePI = Double.parseDouble(angle.substring(0, angle.indexOf('\u03C0') - 1));
	            angleValue = angleNumBeforePI * Math.PI;
	        }
	    }
	    else
	        angleValue = Double.parseDouble(angle);
	    
	    System.out.print("Is the angle in degrees or radians? ");
	    String angleType = angleInput.next();
	    
	    if (angleType.equals("radians")) {
	        if (angleValue % Math.PI == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            answer = Math.atan(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else if (angleType.equalsIgnoreCase("degrees")) {
	        if (angleValue % 180 == 0) {
	            System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	            System.exit(1);
	        }
	        else {
	            angleValue = Math.toRadians(angleValue);
	            answer = Math.atan(angleValue);
	            System.out.print("\u001B[1m\u001B[4mAns: " + answer + "\u001B[0m");
	        }
	    }
	    else {
	        System.out.print("\u001B[31m\u001B[1mError: invalid angle type\u001B[0m");
	        System.exit(1);
	    }
	}
	
	public static void averageOperation() {
	    Scanner numInput = new Scanner(System.in);
	    System.out.print("How many numbers are you entering: ");
	    int amountOfNums = numInput.nextInt();
	    System.out.print("Enter your numbers: ");
	    
	    double sum = 0;
	    for (int i = 1; i <= amountOfNums; i++) {
	        String nextNum = numInput.next();
	        checkIfNumber(nextNum);
	        double nextNumValue = Double.parseDouble(nextNum);
	        sum = sum + nextNumValue;
	    }
	    double average = sum / (double)amountOfNums;
	    System.out.print("\u001B[1m\u001B[4mAns: " + average + "\u001B[0m");
	}
	
	public static void factorOperation() {
	    Scanner numInput = new Scanner(System.in);
	    System.out.print("Please enter an integer: ");
	    String num = numInput.next();
	    checkIfNumber(num);
	    int numValue = Integer.parseInt(num);
	    
	    String factorList = "";
	    for (int f = 1; f <= numValue; f++) {
	        if (numValue % f == 0) 
	            factorList += " " + f;
	    }
	    System.out.print("\u001B[1m\u001B[4mFactors of " + numValue + ":" + factorList + "\u001B[0m");
	}
	
	public static void inverseOperation() {
	    Scanner numInput = new Scanner(System.in);
	    System.out.print("Enter the # you want to find the inverse of: ");
	    String num = numInput.next();
	    checkIfNumber(num);
	    double numValue = Double.parseDouble(num);
	    
	    if (numValue == 0) {
	        System.out.print("\u001B[31m\u001B[1mError: cannot divide by 0\u001B[0m");
	        System.exit(1);
	    }
	    
	    double inverse = 1.0 / numValue;
	    System.out.print("\u001B[1m\u001B[4mInverse: " + inverse + "\u001B[0m");
	}
	
	public static void checkIfPrime() {
	    Scanner numInput = new Scanner(System.in);
	    System.out.print("Enter an integer: ");
	    String num = numInput.next();
	    checkIfNumber(num);
	    int numValue = Integer.parseInt(num);
	    
	    int numOfFactors = 0;
	    for (int f = 1; f <= numValue; f++) {
	        if (numValue % f == 0) 
	            numOfFactors++;
	    }
	    
	    if (numOfFactors == 2)
	        System.out.print("\u001B[1m\u001B[4mAns: Prime\u001B[0m");
	    else 
	        System.out.print("\u001B[1m\u001B[4mAns: Not prime\u001B[0m");
	}
	
	public static void checkIfNumber (String input) {
	    if (input.contains("..")) {
	        System.out.print("\u001B[31m\u001B[1mError: invalid input\u001B[0m");
	        System.exit(1);
	    }
	    else if (input.contains("/")) {
	        System.out.print("\u001B[31m\u001B[1mError: fractions not allowed\u001B[0m");
	        System.exit(1);
	    }
	    else {
	        for (int x = 0; x <= input.length() - 1; x++) {
	            char ch = input.charAt(x);
	            if (!(ch >= '0' && ch <= '9') && !(ch == '.') && !(ch == '\u03C0') && !(ch == '-')) {
	                System.out.print("\u001B[31m\u001B[1mError: invalid input\u001B[0m");
	                System.exit(1);
	            }
	        }
	    }
	}
}