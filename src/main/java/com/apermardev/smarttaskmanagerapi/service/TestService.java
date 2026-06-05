package com.apermardev.smarttaskmanagerapi.service;

import com.apermardev.smarttaskmanagerapi.entity.Test;
import com.apermardev.smarttaskmanagerapi.repository.TestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TestService {

    private final TestRepository repository;

    public TestService(TestRepository repository) {
        this.repository = repository;
    }

    public List<Test> listar() {
        return repository.findAll();
    }

    public Test guardar(Test test) {
        return repository.save(test);
    }
}