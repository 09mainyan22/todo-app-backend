package com.babyq.todoapp.service;

import com.babyq.todoapp.dto.TodoRequest;
import com.babyq.todoapp.dto.TodoResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {

    private final List<TodoResponse> todos = new ArrayList<>();
    private Long nextId = 3L;

    public TodoService() {
        todos.add(new TodoResponse(1L, "Spring勉強"));
        todos.add(new TodoResponse(2L, "Vue勉強"));
    }

    public List<TodoResponse> getTodos() {
        return todos;
    }

    public TodoResponse getTodo(Long id) {
        return todos.stream()
                .filter(todo -> todo.getId().equals(id))
                .findFirst()
                .orElseThrow();
    }

    public TodoResponse createTodo(TodoRequest request) {
        TodoResponse todo = new TodoResponse(nextId, request.getTitle());
        todos.add(todo);
        nextId++;
        return todo;
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        TodoResponse todo = getTodo(id);
        todos.remove(todo);

        TodoResponse updatedTodo = new TodoResponse(id, request.getTitle());
        todos.add(updatedTodo);

        return updatedTodo;
    }

    public void deleteTodo(Long id) {
        TodoResponse todo = getTodo(id);
        todos.remove(todo);
    }
}