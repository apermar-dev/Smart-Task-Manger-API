package com.apermardev.smarttaskmanagerapi.dto;

import com.apermardev.smarttaskmanagerapi.entity.Priority;
import com.apermardev.smarttaskmanagerapi.entity.Status;

import java.time.LocalDate;

public class TaskRequest {

    private String title;
    private String description;
    private Priority priority;
    private Status status;
    private LocalDate creationDate;
    private LocalDate deadline;

    // Getters y Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
}