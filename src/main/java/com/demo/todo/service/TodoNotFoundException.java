package com.demo.todo.service;

import java.util.UUID;

public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(UUID id) {
        super("Todo with id '%s' was not found".formatted(id));
    }
}
