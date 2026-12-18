package com.miniharness.service;
import com.miniharness.model.Task;
import com.miniharness.model.TaskStatus;

import org.springframework.stereotype.Service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class TaskService {

    private final Map<String, Task> tasks = new HashMap<>();

    public Task createTask(String instruction) {

        String taskId = UUID.randomUUID().toString();

        Task task = new Task(taskId, instruction);

        tasks.put(taskId, task);

        return task;
    }

    public Task executeTask(String taskId) {

        Task task = tasks.get(taskId);

        if (task == null) {
            throw new RuntimeException("Task not found");
        }

        task.markRunning();

        task.complete("Task executed successfully");

        return task;
    }

    public Task getTask(String taskId) {

        return tasks.get(taskId);
    }
}