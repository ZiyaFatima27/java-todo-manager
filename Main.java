import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Task / To-Do Manager ===");
            System.out.println("1. Add Task");
            System.out.println("2. List All Tasks");
            System.out.println("3. List Pending Tasks");
            System.out.println("4. List Completed Tasks");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. Delete Task");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next(); // clear invalid input
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();
                    manager.addTask(title, desc);
                    break;
                case 2:
                    manager.listAllTasks();
                    break;
                case 3:
                    manager.listPendingTasks();
                    break;
                case 4:
                    manager.listCompletedTasks();
                    break;
                case 5:
                    System.out.print("Enter task ID to mark completed: ");
                    int completeId = scanner.nextInt();
                    manager.markTaskCompleted(completeId);
                    break;
                case 6:
                    System.out.print("Enter task ID to delete: ");
                    int deleteId = scanner.nextInt();
                    manager.deleteTask(deleteId);
                    break;
                case 0:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
