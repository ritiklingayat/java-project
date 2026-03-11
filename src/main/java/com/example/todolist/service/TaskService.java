package com.example.todolist.service;

import com.example.todolist.models.Task;

import java.util.List;

public interface TaskService {

   public List<Task> getAllTask();

    public Task addTask(Task task);

    public List<Task> compltedTask();

    public  List<Task> inCompltedTask();

    public  Task taskFindById(Long id);

    public Task deleteTaskById(Long id);

    public Task updatTask(Task task);
}
