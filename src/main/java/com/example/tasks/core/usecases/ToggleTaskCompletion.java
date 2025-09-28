package com.example.tasks.core.usecases;

import com.example.tasks.application.TaskRepository;

public class ToggleTaskCompletion {
    private final TaskRepository repo;

    public ToggleTaskCompletion(TaskRepository repo) {
        this.repo = repo;
    }

    public void execute(String id) {
        var optionalTask = repo.findById(id);
        if (optionalTask.isPresent()) {
            var task = optionalTask.get();
            task.toggleCompleted();
            repo.save(task);
        } else {
            throw new IllegalArgumentException("Task with id " + id + "is not found");
        }
    }
}
