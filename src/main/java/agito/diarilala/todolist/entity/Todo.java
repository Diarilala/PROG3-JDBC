package agito.diarilala.todolist.entity;

import java.time.Instant;
import java.time.LocalDateTime;

public class Todo {

    private int id;
    private String title;
    private String description;
    private boolean completed;
    private Instant createdAt;
    private Instant deadline;

    public int getId() {
        return id;
    };
    public void setId(int id) {
        this.id = id;
    };
    public String getTitle() {
        return title;
    };
    public void setTitle(String title) {
        this.title = title;
    };
    public String getDescription() {
        return description;
    };
    public void setDescription(String description) {
        this.description = description;
    };
    public boolean isCompleted() {
        return completed;
    };
    public void setCompleted(boolean completed) {
        this.completed = completed;
    };
    public Instant getCreatedAt() {
        return createdAt;
    };
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    };
    public Instant getDeadline() {
        return deadline;
    };
    public void setDeadline(Instant deadline) {
        this.deadline = deadline;
    };
}
