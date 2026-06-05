package com.apermardev.smarttaskmanagerapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private LocalDate creationDate;
    private LocalDate deadline;

    public Task(String title, String description, Priority priority, Status status, LocalDate creationDate, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.creationDate = creationDate;
        this.deadline = deadline;
    }
}
