package com.apermardev.smarttaskmanagerapi.repository;

import com.apermardev.smarttaskmanagerapi.entity.Test;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepository extends JpaRepository<Test, Long> {
}
