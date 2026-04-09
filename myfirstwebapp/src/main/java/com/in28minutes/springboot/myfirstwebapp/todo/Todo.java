package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

@Entity
public class Todo {


    @Id
    @GeneratedValue
    private int id;
    private String username;

    @Size(min=10 , message = "Enter atleast 10 char")
    private String description;
    
    private LocalDate targetedDate;
    private boolean done;

    public Todo()
    {
        
    }

    public Todo(String description, boolean done, int id, LocalDate targetedDate, String username) {
        this.description = description;
        this.done = done;
        this.id = id;
        this.targetedDate = targetedDate;
        this.username = username;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getTargetedDate() {
        return targetedDate;
    }

    public void setTargetedDate(LocalDate targetedDate) {
        this.targetedDate = targetedDate;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Todo{");
        sb.append("id=").append(id);
        sb.append(", username=").append(username);
        sb.append(", description=").append(description);
        sb.append(", targetedDate=").append(targetedDate);
        sb.append(", done=").append(done);
        sb.append('}');
        return sb.toString();
    }
    
    
}
