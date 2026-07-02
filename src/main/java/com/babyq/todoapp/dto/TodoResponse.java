package com.babyq.todoapp.dto;

public class TodoResponse {

    private Long id;
    private String title;

    public TodoResponse(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
