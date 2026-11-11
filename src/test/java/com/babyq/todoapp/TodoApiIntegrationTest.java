package com.babyq.todoapp;

import com.babyq.todoapp.dto.TodoRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TodoApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTodo_shouldReturn201AndCreatedTodo() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("VueでTODOを作る");

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("VueでTODOを作る"));
    }

    @Test
    void createTodoWithBlankTitle_shouldReturn400() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("   ");

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getTodo_shouldReturn404WhenNotFound() throws Exception {
        mockMvc.perform(get("/todos/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateTodo_shouldReturnUpdatedTodo() throws Exception {
        TodoRequest createRequest = new TodoRequest();
        createRequest.setTitle("最初のタイトル");

        String createdResponse = mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(createdResponse).get("id").asLong();

        TodoRequest updateRequest = new TodoRequest();
        updateRequest.setTitle("更新後タイトル");

        mockMvc.perform(put("/todos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("更新後タイトル"));
    }

    @Test
    void deleteTodo_shouldReturn204() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("削除予定");

        String createdResponse = mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(createdResponse).get("id").asLong();

        mockMvc.perform(delete("/todos/{id}", id))
                .andExpect(status().isNoContent());
    }
}
