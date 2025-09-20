package com.example.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.todo.entity.Task;
import com.example.todo.repository.TaskRepository;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }
    
    public Task createTask(Task task) {
        if (taskRepository.existsByTask(task.getTask())) {
            throw new RuntimeException("Task already exists!");
        }
        return taskRepository.save(task);
    }
    
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        
        if (taskDetails.getTask() != null) {
            // Check if the new task name already exists (excluding current task)
            if (!task.getTask().equals(taskDetails.getTask()) && 
                taskRepository.existsByTask(taskDetails.getTask())) {
                throw new RuntimeException("Task already exists!");
            }
            task.setTask(taskDetails.getTask());
        }
        
        if (taskDetails.getIsComplete() != null) {
            task.setIsComplete(taskDetails.getIsComplete());
        }
        
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}