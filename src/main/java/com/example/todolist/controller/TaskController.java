package com.example.todolist.controller;

import com.example.todolist.models.Task;
import com.example.todolist.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/addtask")
    public Task addTask(@RequestBody Task task)
    {
        return taskService.addTask(task);
    }

    @GetMapping("/")
    public List<Task> getAllTask()
    {
        return taskService.getAllTask();
    }

    @GetMapping("/Completed")
    public List<Task> completedTask()
    {
        return taskService.compltedTask();
    }

    @GetMapping("/inCompleted")
    public List<Task> inCompleteTask()
    {
        return taskService.inCompltedTask();
    }

    @GetMapping("/{id}")
    public Task TaskById(@PathVariable("id") Long id)
    {
        return taskService.taskFindById(id);
    }

    @DeleteMapping("/delete/{id}")
    public Task deleteTaskById(@PathVariable("id") Long id)
    {
        return taskService.deleteTaskById(id);
    }

    @PutMapping("/update/{id}")
    public Task updateTask(@PathVariable("id") Long id , @RequestBody Task task)
    {
        task.setId(id);
        return taskService.updatTask(task);
    }

}
