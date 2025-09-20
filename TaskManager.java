package org.example;

import java.util.*;

public class TaskManager {
    private final Set<Task> tasks = new TreeSet<>();
    private final Map<Long, Task> taskById = new HashMap<>();
    private final Map<String, Set<Task>> tasksByDate = new HashMap<>();
    private long nextId = 101;

    public void addTask(String message, String date) {
        Task newTask = new Task(nextId++, message, date);

        tasks.add(newTask);
        taskById.put(newTask.getId(), newTask);

        tasksByDate.putIfAbsent(date, new TreeSet<>());
        tasksByDate.get(date).add(newTask);

        System.out.println("Task added successfully!");
        showAllTasks();
    }

    public void deleteTask(long id) {
        Task taskToDelete = taskById.get(id);

        if (taskToDelete == null) {
            System.out.println("No task found with ID: " + id);
            return;
        }

        tasks.remove(taskToDelete);
        taskById.remove(id);

        Set<Task> dateTasks = tasksByDate.get(taskToDelete.getDate());
        if (dateTasks != null) {
            dateTasks.remove(taskToDelete);
            if (dateTasks.isEmpty()) {
                tasksByDate.remove(taskToDelete.getDate());
            }
        }

        System.out.println("Task deleted successfully!");
        showAllTasks();
    }

    public void viewTaskById(long id) {
        Task task = taskById.get(id);
        if (task != null) {
            System.out.println("Task found:");
            System.out.println(task);
        } else {
            System.out.println("No task found with ID: " + id);
        }
    }

    public void viewTasksByDate(String date) {
        Set<Task> dateTasks = tasksByDate.get(date);
        if (dateTasks != null && !dateTasks.isEmpty()) {
            System.out.println("Tasks for date " + date + ":");
            for (Task task : dateTasks) {
                System.out.println(task);
            }
        } else {
            System.out.println("No tasks found for date: " + date);
        }
    }

    public void showAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nAll Tasks:");
            System.out.println("----------");
            for (Task task : tasks) {
                System.out.println(task);
            }
            System.out.println("----------\n");
        }
    }
}