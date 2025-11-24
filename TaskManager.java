import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public void addTask(String title, String description) {
        Task task = new Task(nextId, title, description);
        tasks.add(task);
        System.out.println("Task added with ID: " + nextId);
        nextId++;
    }

    public void listAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("All Tasks:");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void listPendingTasks() {
        boolean found = false;
        System.out.println("Pending Tasks:");
        for (Task task : tasks) {
            if (!task.isCompleted()) {
                System.out.println(task);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No pending tasks.");
        }
    }

    public void listCompletedTasks() {
        boolean found = false;
        System.out.println("Completed Tasks:");
        for (Task task : tasks) {
            if (task.isCompleted()) {
                System.out.println(task);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No completed tasks.");
        }
    }

    public void markTaskCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                System.out.println("Task " + id + " marked as completed.");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public void deleteTask(int id) {
        Task toRemove = null;
        for (Task task : tasks) {
            if (task.getId() == id) {
                toRemove = task;
                break;
            }
        }
        if (toRemove != null) {
            tasks.remove(toRemove);
            System.out.println("Task " + id + " deleted.");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }
}
