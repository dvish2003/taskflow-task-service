package com.taskflow.taskservice.service;

import com.taskflow.taskservice.entity.Task;
import java.util.List;

public interface TaskService {
    List<Task> getUserTasks(String userId);
    Task createTask(Task task);
    Task updateTask(String id, Task taskDetails);
    void deleteTask(String id);
    Task markComplete(String id);
}
