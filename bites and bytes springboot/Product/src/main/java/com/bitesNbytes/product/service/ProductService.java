package com.bitesNbytes.product.service;

import com.bitesNbytes.product.dto.CategoryDTO;
import com.bitesNbytes.product.dto.ProductDTO;
import com.bitesNbytes.product.entity.Category;
import com.bitesNbytes.product.entity.Product;
import com.bitesNbytes.product.exception.CategoryNotFoundException;
import com.bitesNbytes.product.mapper.ProductMapper;
import com.bitesNbytes.product.repository.CategoryRepository;
import com.bitesNbytes.product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductDTO createProduct(ProductDTO productDTO){
      Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()-> new CategoryNotFoundException("Category id " +productDTO.getCategoryId()+ " Not Found"));

      //DTO to entity

      Product product = ProductMapper.toProductEntity(productDTO, category);
      product = productRepository.save(product);

      // Entity to dto
        return ProductMapper.toProductDTO(product);
    }

    // Get All Products
    public List<ProductDTO> getAllProduct(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    // Get Product By Id
    public ProductDTO getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found"));
        return ProductMapper.toProductDTO(product);
    }

    // update Product
    public ProductDTO updateProduct(Long id, ProductDTO productDTO){
        Product product = productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found"));
        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()->new RuntimeException("Category not found"));
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        productRepository.save(product);
        return ProductMapper.toProductDTO(product);
    }

    public String deleteProduct(Long id){
        productRepository.deleteById(id);
        return "Product "+ id + " has been deleted!";
    }

}


