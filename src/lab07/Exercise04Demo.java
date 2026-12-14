package lab07;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Exercise04Demo {
    private static void readFile(String path) {
        File file = new File(path);
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
        }
    }

    public static void main(String[] args) {
        readFile("data.txt");
        readFile("missing.txt");
    }
}