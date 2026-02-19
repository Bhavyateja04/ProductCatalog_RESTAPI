package com.example.productcatalog.controller;

import com.example.productcatalog.dto.CategoryRequestDTO;
import com.example.productcatalog.service.CategoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
class CategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CategoryService categoryService;

    @Test
    void shouldCreateAndFetchCategory() throws Exception {

        // mock create
        Mockito.when(categoryService.create(Mockito.any()))
                .thenReturn(new com.example.productcatalog.model.Category(1L, "Books"));

        CategoryRequestDTO dto = new CategoryRequestDTO();
        dto.setName("Books");

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Books"));

        // mock getAll
        Mockito.when(categoryService.getAll())
                .thenReturn(List.of(new com.example.productcatalog.model.Category(1L, "Books")));

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Books"));
    }
}
