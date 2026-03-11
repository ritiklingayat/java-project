package com.example.todolist.service;

import com.example.todolist.models.Task;
import com.example.todolist.repositories.TaskRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImp implements TaskService{

    @Autowired
    private TaskRepositorie taskRepositorie;

    @Override
    public List<Task> getAllTask() {
       return taskRepositorie.findAll();
    }

    @Override
    public Task addTask(Task task) {
        taskRepositorie.save(task);
        return task;
    }

    @Override
    public List<Task> compltedTask() {
        return taskRepositorie.findByCompletedTrue();
    }

    @Override
    public List<Task> inCompltedTask() {
        return taskRepositorie.findByCompletedFalse();
    }

    @Override
    public Task taskFindById(Long id) {
        return taskRepositorie.findById(id).get();
    }

    @Override
    public Task deleteTaskById(Long id) {
        Task t = taskRepositorie.findById(id).get();
        taskRepositorie.delete(t);
        return t;
    }

    @Override
    public Task updatTask(Task task) {
         taskRepositorie.save(task);
        return task;
    }
}
