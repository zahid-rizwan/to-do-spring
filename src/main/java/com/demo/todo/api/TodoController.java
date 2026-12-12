package com.demo.todo.api;

import java.net.URI;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.todo.domain.TodoStatus;
import com.demo.todo.service.TodoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public Page<TodoResponse> findAll(
            @RequestParam(required = false) TodoStatus status,
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return todoService.findAll(status, pageable).map(TodoResponse::from);
    }

    @GetMapping("/{id}")
    public TodoResponse findById(@PathVariable UUID id) {
        return TodoResponse.from(todoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoCreateRequest request) {
        TodoResponse response = TodoResponse.from(todoService.create(request.title(), request.description()));
        return ResponseEntity.created(URI.create("/api/v1/todos/" + response.id())).body(response);
    }

    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable UUID id, @Valid @RequestBody TodoUpdateRequest request) {
        return TodoResponse.from(todoService.update(
                id, request.title(), request.description(), request.status()));
    }

    @PatchMapping("/{id}/status")
    public TodoResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody TodoStatusRequest request) {
        return TodoResponse.from(todoService.updateStatus(id, request.status()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
