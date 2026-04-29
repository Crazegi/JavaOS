import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileEngine {
    public static void createFile(Scanner scanner)
    {
        System.out.print("Provide File Name: ");
        String userString = scanner.next();

        try {
            File userFile = new File(userString);
            if (userFile.createNewFile()) {
                System.out.println("File created: " + userFile.getName());
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("An error occurred");
            e.printStackTrace();
        }
    }

    public static void writeToFile(Scanner scanner)
    {
        try {
            System.out.print("Choose file to write to: ");
            String userFile = scanner.next();
            FileWriter writer = new FileWriter(userFile);

            System.out.print("Input text: ");
            scanner.nextLine();
            String userInput = scanner.nextLine();

            writer.write(userInput);
            writer.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
