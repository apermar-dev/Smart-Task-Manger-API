package com.apermardev.smarttaskmanagerapi.controller;

import com.apermardev.smarttaskmanagerapi.entity.Test;
import com.apermardev.smarttaskmanagerapi.service.TestService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    private final TestService service;

    public TestController(TestService service) {
        this.service = service;
    }

    @GetMapping
    public List<Test> listar() {
        return service.listar();
    }

    @PostMapping
    public Test crear(@RequestBody Test test) {
        return service.guardar(test);
    }
}