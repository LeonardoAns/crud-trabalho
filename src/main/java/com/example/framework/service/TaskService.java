package com.example.framework.service;

import com.example.framework.dto.request.TaskRequestDto;
import com.example.framework.dto.response.TaskResponseDto;
import com.example.framework.entity.Task;
import com.example.framework.exceptions.base.NotFoundException;
import com.example.framework.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private TaskRepository taskRepository;

    public void createTask(TaskRequestDto taskRequestDto) {
        Task task = new Task(
                taskRequestDto.getTitle(),
                taskRequestDto.getDescription(),
                taskRequestDto.getCompleted()
        );

        this.taskRepository.save(task);
    }

    public TaskResponseDto getTaskById(Long id) {
        Task task = this.taskRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Task not found")
        );

        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted()
        );
    }

    public List<TaskResponseDto> getAllTasks() {
        List<Task> tasks = this.taskRepository.findAll();
        return tasks
                .stream()
                .map(this::buildResponseItem)
                .toList();
    }

    public void deleteTaskById(Long id) {
        Task task = this.taskRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Task not found")
        );
        this.taskRepository.deleteById(task.getId());
    }

    public void updateTask(TaskRequestDto taskRequestDto, Long id) {
        Task task = this.taskRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Task not found")
        );
        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setCompleted(taskRequestDto.getCompleted());

        this.taskRepository.save(task);
    }

    public TaskResponseDto buildResponseItem(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted()
        );
    }
}
