package com.babyq.todoapp.dto;

import jakarta.validation.constraints.NotBlank;

public class TodoRequest {
    @NotBlank(message = "title is required")
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}