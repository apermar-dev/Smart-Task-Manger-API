package com.apermardev.smarttaskmanagerapi.service;

import com.apermardev.smarttaskmanagerapi.dto.TaskRequest;
import com.apermardev.smarttaskmanagerapi.entity.Task;
import com.apermardev.smarttaskmanagerapi.entity.Test;
import com.apermardev.smarttaskmanagerapi.repository.TaskRepository;
import com.apermardev.smarttaskmanagerapi.repository.TestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskRequest> list() {
        return repository.findAll();
    }

    public TaskRequest save(Task task) {
        return repository.save(task);
    }
}
