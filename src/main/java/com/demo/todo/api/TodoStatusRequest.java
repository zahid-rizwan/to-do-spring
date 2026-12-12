package com.demo.todo.api;

import com.demo.todo.domain.TodoStatus;

import jakarta.validation.constraints.NotNull;

public record TodoStatusRequest(@NotNull TodoStatus status) {
}
