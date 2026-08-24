class Calculator {

    public int divide(int numerator, int denominator) {
        return numerator / denominator;
    }

    public int accessArray(int[] arr, int index) {
        return arr[index];
    }

    public int parseNumber(String value) {
        return Integer.parseInt(value);
    }

    public int divideWithPartialHandling(int numerator, int denominator) throws ArithmeticException {
        try {
            return numerator / denominator;
        } catch (ArithmeticException e) {
            System.out.println("[Partial Handling] Logging error before re-throwing: " + e.getMessage());
            throw e;
        }
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        int[] numbers = {10, 20, 30};

        System.out.println("===== Test 1: Division by Zero (ArithmeticException) =====");
        try {
            int result = calc.divide(50, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("Finally: Division attempt (by zero) completed.\n");
        }

        System.out.println("===== Test 2: Invalid Array Index (ArrayIndexOutOfBoundsException) =====");
        try {
            int value = calc.accessArray(numbers, 5);
            System.out.println("Value: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        } finally {
            System.out.println("Finally: Array access attempt completed.\n");
        }

        System.out.println("===== Test 3: Invalid Number String (NumberFormatException) =====");
        try {
            int parsed = calc.parseNumber("12abc");
            System.out.println("Parsed value: " + parsed);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } finally {
            System.out.println("Finally: Parsing attempt completed.\n");
        }

        System.out.println("===== Test 4: Re-throwing Exception After Partial Handling =====");
        try {
            calc.divideWithPartialHandling(100, 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught re-thrown ArithmeticException in main: " + e.getMessage());
        } finally {
            System.out.println("Finally: Re-throw demonstration completed.\n");
        }

        System.out.println("===== Test 5: Valid Operations (No Exceptions) =====");
        try {
            System.out.println("Division 100 / 5 = " + calc.divide(100, 5));
            System.out.println("Array element at index 1 = " + calc.accessArray(numbers, 1));
            System.out.println("Parsed \"42\" = " + calc.parseNumber("42"));
        } catch (Exception e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        } finally {
            System.out.println("Finally: Valid operations completed.");
        }
    }
}
