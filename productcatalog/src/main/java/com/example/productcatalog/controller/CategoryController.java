package com.example.productcatalog.controller;

import com.example.productcatalog.dto.CategoryRequestDTO;
import com.example.productcatalog.model.Category;
import com.example.productcatalog.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category create(@Valid @RequestBody CategoryRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Category> getAll() {
        return service.getAll();
    }
    @GetMapping("/{id}")
public Category getById(@PathVariable Long id) {
    return service.getById(id);
}

@PutMapping("/{id}")
public Category update(@PathVariable Long id, @Valid @RequestBody CategoryRequestDTO dto) {
    return service.update(id, dto);
}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void delete(@PathVariable Long id) {
    service.delete(id);
}

}
