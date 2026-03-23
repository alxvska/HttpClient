package student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoHttpClient client = new TodoHttpClient();
        TarotHttpClient tarotClient = new TarotHttpClient();

        while (true) {
            printMainMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "View my to-dos":
                    new TodosMenu(scanner, client).run();
                    break;
                case "Get tarot prediction":
                    System.out.println(tarotClient.getRandomCards());
                    break;
                case "exit":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("???????");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("What are you up for?");
        System.out.println("View my to-dos");
        System.out.println("Get tarot prediction");
        System.out.println("exit");
        System.out.print(": ");
    }
}