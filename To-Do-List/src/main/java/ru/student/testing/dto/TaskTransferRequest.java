package ru.student.testing.dto;

import lombok.Data;

@Data
public class TaskTransferRequest {
    private Long taskId;
    private Long targetAccountId;
}