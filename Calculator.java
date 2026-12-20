public class Calculator {

    // Application code
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    // Automated test cases
    public static void testAdd() {
        if (add(20, 20) != 40) {
            throw new AssertionError("Addition Test Failed");
        }
        System.out.println("Addition Test Passed");
    }

    public static void testSubtract() {
        if (subtract(30, 10) != 20) {
            throw new AssertionError("Subtraction Test Failed");
        }
        System.out.println("Subtraction Test Passed");
    }

    public static void testMultiply() {
        if (multiply(5, 4) != 20) {
            throw new AssertionError("Multiplication Test Failed");
        }
        System.out.println("Multiplication Test Passed");
    }

    // Main application
    public static void main(String[] args) {

        System.out.println("Student Calculator Application");

        System.out.println("Addition: " + add(10, 10));
        System.out.println("Subtraction: " + subtract(30, 10));
        System.out.println("Multiplication: " + multiply(5, 4));

        System.out.println("\nExecuting Automated Tests...\n");

        testAdd();
        testSubtract();
        testMultiply();

        System.out.println("\nAll Tests Passed!");
    }
}
