package TODO;

import java.io.*;
import java.util.*;

class Task {
    int id;
    String title;
    boolean completed;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    @Override
    public String toString() {
        return id + ". " + title + (completed ? " [✔]" : " [ ]");
    }
}

public class Todo {

    static List<Task> tasks = new ArrayList<>();
    static final String FILE_NAME = "tasks.txt";
    static int nextId = 1;

    public static void main(String[] args) {
        loadTasks();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- TO-DO LIST ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Toggle Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String title = sc.nextLine();
                    addTask(title);
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int id = sc.nextInt();
                    toggleTask(id);
                    break;

                case 4:
                    System.out.print("Enter task ID: ");
                    int deleteId = sc.nextInt();
                    deleteTask(deleteId);
                    break;

                case 5:
                    saveTasks();
                    System.out.println("Saved! Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ✅ Add Task
    static void addTask(String title) {
        tasks.add(new Task(nextId++, title));
        System.out.println("Task added!");
    }

    // ✅ View Tasks
    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    // ✅ Toggle Complete
    static void toggleTask(int id) {
        for (Task t : tasks) {
            if (t.id == id) {
                t.completed = !t.completed;
                System.out.println("Task updated!");
                return;
            }
        }
        System.out.println("Task not found!");
    }

    // ✅ Delete Task (fixed)
    static void deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.id == id);

        if (removed) {
            System.out.println("Task deleted!");
        } else {
            System.out.println("Task not found!");
        }
    }

    // ✅ Save Tasks to File
    static void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.write(t.id + "|" + t.title + "|" + t.completed);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks!");
        }
    }

    // ✅ Load Tasks from File
    static void loadTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                boolean completed = Boolean.parseBoolean(parts[2]);

                Task task = new Task(id, title);
                task.completed = completed;

                tasks.add(task);

                // 🔥 update nextId properly
                nextId = Math.max(nextId, id + 1);
            }

        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }
}