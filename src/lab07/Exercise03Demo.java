package lab07;

import java.util.Scanner;

public class Exercise03Demo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter index: ");
        try {
            int index = scanner.nextInt();
            System.out.println("value: " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range");
        } finally {
            scanner.close();
        }
    }
}