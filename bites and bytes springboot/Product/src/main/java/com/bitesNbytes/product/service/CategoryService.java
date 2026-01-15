package com.bitesNbytes.product.service;

import com.bitesNbytes.product.dto.CategoryDTO;
import com.bitesNbytes.product.entity.Category;
import com.bitesNbytes.product.exception.CategoryAlreadyExistsException;
import com.bitesNbytes.product.mapper.CategoryMapper;
import com.bitesNbytes.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryService {
    private CategoryRepository categoryRepository;

    // create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Optional<Category> optionalCategory = categoryRepository.findByName(categoryDTO.getName());
        if(optionalCategory.isPresent()){
            throw new CategoryAlreadyExistsException("Category "+ categoryDTO.getName() +" already exists!");
        }
        //DTO to entity
        Category category = CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);

        //entity to DTO
        return CategoryMapper.toCategoryDTO(category);

    }
    //get all category
    public List<CategoryDTO> getAllCategories(){
      return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
    }


    // get category by id
    public CategoryDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Category not found"));
        return CategoryMapper.toCategoryDTO(category);
    }
    // delete category
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category "+ id + " has been deleted!";
    }
}
