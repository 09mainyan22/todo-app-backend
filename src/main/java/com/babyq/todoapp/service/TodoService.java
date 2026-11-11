package com.babyq.todoapp.service;

import com.babyq.todoapp.dto.TodoRequest;
import com.babyq.todoapp.dto.TodoResponse;
import com.babyq.todoapp.entity.Todo;
import com.babyq.todoapp.exception.TodoNotFoundException;
import com.babyq.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<TodoResponse> getTodos() {
        return todoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public TodoResponse getTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        return toResponse(todo);
    }

    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = todoRepository.save(new Todo(request.getTitle().trim()));
        return toResponse(todo);
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        todo.updateTitle(request.getTitle().trim());
        Todo updatedTodo = todoRepository.save(todo);
        return toResponse(updatedTodo);
    }

    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        todoRepository.deleteById(id);
    }

    private TodoResponse toResponse(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTitle());
    }
}
