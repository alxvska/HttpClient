package student;

import java.util.Scanner;

public class TodosMenu {

    private final Scanner scanner;
    private final TodoHttpClient client;

    public TodosMenu(Scanner scanner, TodoHttpClient client) {
        this.scanner = scanner;
        this.client  = client;
    }

    public void run() {
        while (true) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "View one task":
                    System.out.print("Give me task id: ");
                    String id = scanner.nextLine().trim();
                    System.out.println(client.get(id));
                    break;
                case "View all tasks":
                    System.out.println(client.getAll());
                    break;
                case "Add a new task":
                    System.out.print("What needs to be done?: ");
                    String title = scanner.nextLine().trim();
                    String postBody = "{\"userId\":1,\"title\":\"" + title + "\",\"completed\":false}";
                    System.out.println(client.post(postBody));
                    break;
                case "Edit a task":
                    System.out.print("Task id? : ");
                    String deleteId = scanner.nextLine().trim();
                    System.out.println(client.delete(deleteId));
                    break;
                case "5":
                    System.out.print("Task id? : ");
                    String putId = scanner.nextLine().trim();
                    System.out.print("What needs to be done? : ");
                    String putTitle = scanner.nextLine().trim();
                    String putBody = "{\"userId\":1,\"title\":\"" + putTitle + "\",\"completed\":false}";
                    System.out.println(client.put(putId, putBody));
                    break;
                case "Go back to main menu":
                    return;
                default:
                    System.out.println("??????");
            }
        }
    }

    private void printMenu() {
        System.out.println("What needs to be done?");
        System.out.println("View one task");
        System.out.println("View all tasks");
        System.out.println("Add a new task");
        System.out.println("Edit a task");
        System.out.println("Go back to main menu");
        System.out.print(": ");
    }
}