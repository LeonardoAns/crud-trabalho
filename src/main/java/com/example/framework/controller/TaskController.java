package com.example.framework.controller;

import com.example.framework.dto.request.TaskRequestDto;
import com.example.framework.dto.response.TaskResponseDto;
import com.example.framework.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@AllArgsConstructor
public class TaskController {

    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Void> createTask(@RequestBody TaskRequestDto taskRequestDto) {
        taskService.createTask(taskRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks() {
        List<TaskResponseDto> taskResponseDtos = taskService.getAllTasks();
        return ResponseEntity.status(HttpStatus.OK).body(taskResponseDtos);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable("taskId") Long taskId) {
        TaskResponseDto taskResponseDto = taskService.getTaskById(taskId);
        return ResponseEntity.status(HttpStatus.OK).body(taskResponseDto);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Void> editTask(@PathVariable("taskId") Long taskId,
                                         @RequestBody TaskRequestDto taskRequestDto) {
        this.taskService.updateTask(taskRequestDto,taskId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/taskId")
    public ResponseEntity<Void> deleteTask(@PathVariable("taskId") Long taskId) {
        this.taskService.deleteTaskById(taskId);
        return ResponseEntity.noContent().build();
    }
}
