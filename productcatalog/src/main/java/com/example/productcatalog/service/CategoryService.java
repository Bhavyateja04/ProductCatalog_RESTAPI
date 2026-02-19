package com.example.productcatalog.service;

import com.example.productcatalog.dto.CategoryRequestDTO;
import com.example.productcatalog.exception.ResourceNotFoundException;
import com.example.productcatalog.model.Category;
import com.example.productcatalog.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category create(CategoryRequestDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        return categoryRepository.save(category);
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
    public Category getById(Long id) {
    return categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
}

public Category update(Long id, CategoryRequestDTO dto) {
    Category category = getById(id);
    category.setName(dto.getName());
    return categoryRepository.save(category);
}

public void delete(Long id) {
    Category category = getById(id);
    categoryRepository.delete(category);
}

}
