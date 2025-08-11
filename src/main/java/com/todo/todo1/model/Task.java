package com.todo.todo1.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "task")
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
     private boolean completed;

    // Getters and setters
    public Task() {}

    public Task(String title) {
        this.title = title;
    }


}
