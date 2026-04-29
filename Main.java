import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int userDecision = 0;


        while (userDecision != 4) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("Choose Operation:");
            System.out.println("1. Math Operations");
            System.out.println("2. File Operations");
            System.out.println("3. Networking Operations");
            System.out.println("4. Exit");
            System.out.print("Awaiting user input: ");

            userDecision = scanner.nextInt();

            switch (userDecision) {
                case 1:
                    Operations.math(scanner);
                    break;
                case 2:
                    Operations.file(scanner);
                    break;
                case 3:
                    Operations.network(scanner);
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }

        scanner.close();
    }
}
