package com.demo.todo.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.todo.domain.Todo;
import com.demo.todo.domain.TodoStatus;
import com.demo.todo.repository.TodoRepository;

@Service
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Page<Todo> findAll(TodoStatus status, Pageable pageable) {
        if (status == null) {
            return todoRepository.findAll(pageable);
        }
        return todoRepository.findAllByStatus(status, pageable);
    }

    public Todo findById(UUID id) {
        return todoRepository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional
    public Todo create(String title, String description) {
        return todoRepository.save(new Todo(title, description));
    }

    @Transactional
    public Todo update(UUID id, String title, String description, TodoStatus status) {
        Todo todo = findById(id);
        todo.updateDetails(title, description);
        todo.changeStatus(status);
        return todo;
    }

    @Transactional
    public Todo updateStatus(UUID id, TodoStatus status) {
        Todo todo = findById(id);
        todo.changeStatus(status);
        return todo;
    }

    @Transactional
    public void delete(UUID id) {
        todoRepository.delete(findById(id));
    }
}
