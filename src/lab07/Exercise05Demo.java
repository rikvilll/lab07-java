package lab07;

public class Exercise05Demo {
    public static double calculateSquareRoot(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("negative number: " + number);
        }
        return Math.sqrt(number);
    }

    public static void main(String[] args) {
        int[] testValues = {9, -4};

        for (int value : testValues) {
            try {
                double root = calculateSquareRoot(value);
                System.out.println("sqrt(" + value + ") = " + root);
            } catch (IllegalArgumentException e) {
                System.out.println("Cannot compute square root: " + e.getMessage());
            }
        }
    }
}