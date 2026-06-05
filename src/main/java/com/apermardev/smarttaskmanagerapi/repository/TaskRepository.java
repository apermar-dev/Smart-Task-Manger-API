package com.apermardev.smarttaskmanagerapi.repository;

import com.apermardev.smarttaskmanagerapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
