package com.miniharness.controller;
import com.miniharness.model.Task;
import com.miniharness.service.TaskService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task createTask(@RequestBody TaskRequest request) {
        return taskService.createTask(request.instruction());
    }

    @PostMapping("/{id}/execute")
    public Task executeTask(@PathVariable String id) {
        return taskService.executeTask(id);
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable String id) {
        return taskService.getTask(id);
    }

    public record TaskRequest(String instruction) {}
}