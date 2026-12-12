package com.demo.todo.api;

import java.time.Instant;
import java.util.UUID;

import com.demo.todo.domain.Todo;
import com.demo.todo.domain.TodoStatus;

public record TodoResponse(
        UUID id,
        String title,
        String description,
        TodoStatus status,
        Instant createdAt,
        Instant updatedAt,
        long version) {

    public static TodoResponse from(Todo todo) {
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.getStatus(),
                todo.getCreatedAt(),
                todo.getUpdatedAt(),
                todo.getVersion());
    }
}
