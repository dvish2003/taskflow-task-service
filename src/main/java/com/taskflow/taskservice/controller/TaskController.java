package com.taskflow.taskservice.controller;

import com.taskflow.taskservice.entity.Task;
import com.taskflow.taskservice.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/user/{userId}")
    public List<Task> getUserTasks(@PathVariable String userId) {
        return taskService.getUserTasks(userId);
    }
    
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }
    
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id, @RequestBody Task taskDetails) {
        return taskService.updateTask(id, taskDetails);
    }
    
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
    }
    
    @PatchMapping("/{id}/complete")
    public Task markComplete(@PathVariable String id) {
        return taskService.markComplete(id);
    }
}
