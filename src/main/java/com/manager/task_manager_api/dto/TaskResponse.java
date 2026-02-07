package com.manager.task_manager_api.dto;

import lombok.Data;

@Data
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String dueDate;
    private String priority;
}
