package ru.student.testing.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.student.testing.dto.TaskTransferRequest;
import ru.student.testing.model.Task;
import ru.student.testing.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/account/{accountId}")
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task, @PathVariable Long accountId) {
        return new ResponseEntity<>(taskService.createTask(task, accountId), HttpStatus.CREATED);
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Task>> getTasksByAccount(@PathVariable Long accountId) {
        return ResponseEntity.ok(taskService.getTasksByAccount(accountId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
        return ResponseEntity.ok(taskService.updateTask(id, task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/transfer")
    public ResponseEntity<Task> transferTask(@RequestBody TaskTransferRequest request) {
        return ResponseEntity.ok(taskService.transferTask(request.getTaskId(), request.getTargetAccountId()));
    }
}