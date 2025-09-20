package org.example;

import java.util.Objects;

/**
 * Data container for individual task elements
 */
public class Task implements Comparable<Task> {
    private final long identifier;
    private final String taskContent;
    private final String dateValue;

    public Task(long identifier, String taskContent, String dateValue) {
        this.identifier = identifier;
        this.taskContent = taskContent;
        this.dateValue = dateValue;
    }

    public long getId() {
        return identifier;
    }

    public String getMessage() {
        return taskContent;
    }

    public String getDate() {
        return dateValue;
    }

    @Override
    public String toString() {
        return "ID: " + identifier + " | Content: " + taskContent + " | Date: " + dateValue;
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) return true;
        if (otherObject == null || getClass() != otherObject.getClass()) return false;
        Task otherTask = (Task) otherObject;
        return identifier == otherTask.identifier;
    }

    @Override
    public int hashCode() {
        return Objects.hash(identifier);
    }

    @Override
    public int compareTo(Task otherTask) {
        return Long.compare(this.identifier, otherTask.identifier);
    }
}
