package com.demo.todo.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.todo.domain.Todo;
import com.demo.todo.domain.TodoStatus;

public interface TodoRepository extends JpaRepository<Todo, UUID> {

    Page<Todo> findAllByStatus(TodoStatus status, Pageable pageable);
}
