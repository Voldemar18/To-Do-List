package ru.student.testing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.testing.model.Account;
import ru.student.testing.model.Task;
import ru.student.testing.repository.AccountRepository;
import ru.student.testing.repository.TaskRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final AccountRepository accountRepository;

    @Transactional
    public Task createTask(Task task, Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + accountId));

        task.setAccount(account);
        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public List<Task> getTasksByAccount(Long accountId) {
        if (!accountRepository.existsById(accountId)) {
            throw new RuntimeException("Account not found with id: " + accountId);
        }
        return taskRepository.findByAccountId(accountId);
    }

    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    @Transactional
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.setTitle(taskDetails.getTitle());
        task.setBody(taskDetails.getBody());
        task.setCompleted(taskDetails.getCompleted());

        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
    }

    @Transactional
    public Task transferTask(Long taskId, Long targetAccountId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));

        Account targetAccount = accountRepository.findById(targetAccountId)
                .orElseThrow(() -> new RuntimeException("Target account not found with id: " + targetAccountId));

        // Check if task already assigned to target account
        if (task.getAccount().getId().equals(targetAccountId)) {
            throw new RuntimeException("Task is already assigned to this account");
        }

        task.setAccount(targetAccount);
        return taskRepository.save(task);
    }
}
