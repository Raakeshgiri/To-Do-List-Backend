package com.example.todo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String task;
    
    @Column(name = "is_complete")
    private Boolean isComplete = false;
    
    // Manual getters and setters (in case Lombok doesn't work)
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTask() {
        return task;
    }
    
    public void setTask(String task) {
        this.task = task;
    }
    
    public Boolean getIsComplete() {
        return isComplete;
    }
    
    public void setIsComplete(Boolean isComplete) {
        this.isComplete = isComplete;
    }
}