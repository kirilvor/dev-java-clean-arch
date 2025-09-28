package com.example.tasks.core.usecases;

import com.example.tasks.application.TaskRepository;

public class DeleteTask {
    private final TaskRepository repo;

    public DeleteTask(TaskRepository repo) {
        this.repo = repo;
    }

    public void execute(String id) {
        var optionalTask = repo.findById(id);
        if (optionalTask.isPresent()) {
            repo.delete(id);
        }
        else {
            throw new IllegalArgumentException("Task with id " + id + "is not found");
        }
    }
}
