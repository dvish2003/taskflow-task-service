package com.taskflow.taskservice.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    private String id;
    
    private String title;
    private String description;
    
    private String status = "PENDING"; // PENDING, IN_PROGRESS, COMPLETED
    private String priority = "MEDIUM"; // LOW, MEDIUM, HIGH
    
    private LocalDateTime dueDate;
    private String userId;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
}
