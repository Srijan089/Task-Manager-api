package com.manager.task_manager_api.service;

import com.manager.task_manager_api.entity.Task;
import com.manager.task_manager_api.repository.TaskRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
    public Task updateTask(Long id, Task updatedTask) {
        Task existing = taskRepository.findById(id).orElseThrow();
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setStatus(updatedTask.getStatus());
        existing.setDueDate(updatedTask.getDueDate());
        return taskRepository.save(existing);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getTasksByStatus(String status) {
        return taskRepository.findByStatus(status);
    }
    public List<Task> getTasksSortedByPriority() {
        return taskRepository.findAll(Sort.by(Sort.Direction.ASC, "priority"));
    }

    public List<Task> getTasksSortedByDueDate() {
        return taskRepository.findAll(Sort.by(Sort.Direction.ASC, "dueDate"));
    }
    public Page<Task> getTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }
    public List<Task> searchTasks(String title) {
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
}
