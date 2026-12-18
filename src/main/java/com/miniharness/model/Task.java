package com.miniharness.model;

public class Task {

    private String taskId;
    private String instruction;
    private TaskStatus status;
    private String result;

    public Task(String taskId, String instruction) {
        this.taskId = taskId;
        this.instruction = instruction;
        this.status = TaskStatus.CREATED;
        this.result = null;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getInstruction() {
        return instruction;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getResult() {
        return result;
    }

    public void markRunning() {
        this.status = TaskStatus.RUNNING;
    }

    public void complete(String result) {
        this.result = result;
        this.status = TaskStatus.COMPLETED;
    }

    public void fail(String reason) {
        this.result = reason;
        this.status = TaskStatus.FAILED;
    }
}