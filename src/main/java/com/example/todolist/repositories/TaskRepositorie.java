package com.example.todolist.repositories;

import com.example.todolist.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepositorie extends JpaRepository<Task, Long> {
    public List<Task> findByCompletedTrue();

    public  List<Task>findByCompletedFalse();
}
