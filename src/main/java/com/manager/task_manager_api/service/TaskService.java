package com.manager.task_manager_api.service;

import com.manager.task_manager_api.entity.Task;
import com.manager.task_manager_api.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
private final TaskRepository taskRepository;
public TaskService(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
}

public Task createTask(Task task) {
    return taskRepository.save(task);
}


public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

}
