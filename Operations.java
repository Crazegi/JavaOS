import java.util.Scanner;

public class Operations {
    public static void math(Scanner scanner)
    {
        System.out.println("Choose math operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Your Input: ");

        int userDecision = scanner.nextInt();

        System.out.println("You chose math operation: " + userDecision);

        double x = -1;
        double y = -1;

        switch (userDecision) {
        case 1:
            System.out.print("X Value: ");
            x = scanner.nextDouble();
            System.out.print("Y Value: ");
            y = scanner.nextDouble();

            double sum = x + y;
            System.out.println("The sum of " + x + " And " + y + " Is " + sum);
            break;
        case 2:
            System.out.print("X Value: ");
            x = scanner.nextDouble();
            System.out.print("Y Value: ");
            y = scanner.nextDouble();

            double difference = x - y;
            System.out.println("Output of subtraction of " + x + " And " + y + " Is " + difference);
            break;
        case 3:
            System.out.print("X Value: ");
            x = scanner.nextDouble();
            System.out.print("Y Value: ");
            y = scanner.nextDouble();

            double product = x * y;
            System.out.println("Output of multiplication of " + x + " And " + y + " Is " + product);
            break;
        case 4:
            System.out.print("X Value: ");
            x = scanner.nextDouble();
            System.out.print("Y Value: ");
            y = scanner.nextDouble();

            double quotient = x / y;
            System.out.println("Output of division of " + x + " And " + y + " Is " + quotient);
            break;
        default:
            System.out.println("Invalid Input");
            break;
        }
    }

    public static void file(Scanner scanner)
    {
        System.out.println("Choose Operation:");
        System.out.println("1. Create Directory");
        System.out.println("2. Create File");
        System.out.println("3. Write To a File");
        System.out.println("4. Delete Directory");
        System.out.println("5. Delete File");
        System.out.print("Your Input: ");

        int userDecision = scanner.nextInt();

        switch (userDecision) {
        case 1:
            System.out.println("Directory creation coming soon...");
            break;
        case 2:
            FileEngine.createFile(scanner);
            break;
        case 3:
            FileEngine.writeToFile(scanner);
            break;
        case 4:
            System.out.println("Directory deletion coming soon...");
            break;
        case 5:
            System.out.println("File deletion coming soon...");
            break;
        default:
            System.out.println("Invalid Input");
            break;
        }
    }

    public static void network(Scanner scanner)
    {
        System.out.println("Network operations menu coming soon...");
    }
}
