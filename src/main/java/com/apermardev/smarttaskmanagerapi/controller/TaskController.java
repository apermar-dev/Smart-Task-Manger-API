package com.apermardev.smarttaskmanagerapi.controller;


import com.apermardev.smarttaskmanagerapi.dto.TaskRequest;
import com.apermardev.smarttaskmanagerapi.entity.Task;
import com.apermardev.smarttaskmanagerapi.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {return taskService.list();}

    @PostMapping
    public Task createTask(@RequestBody TaskRequest taskRequest) {
        return taskService.save(taskRequest);
    }
}
