package com.ecommerce.product.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecommerce.product.repository.ProductRepository;

import com.ecommerce.product.dto.ProductRequestDTO;
import com.ecommerce.product.dto.ProductResponseDTO;
import com.ecommerce.product.entity.Product;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {

		// Step 1: Convert DTO into Entity
		Product product = new Product();

		product.setName(requestDTO.getName());
		product.setDescription(requestDTO.getDescription());
		product.setPrice(requestDTO.getPrice());
		product.setQuantity(requestDTO.getQuantity());
		product.setCategory(requestDTO.getCategory());

		// Step 2: Save Product into Database
		Product savedProduct = productRepository.save(product);

		// Step 3: Convert Entity into Response DTO
		ProductResponseDTO responseDTO = new ProductResponseDTO();

		responseDTO.setId(savedProduct.getId());
		responseDTO.setName(savedProduct.getName());
		responseDTO.setDescription(savedProduct.getDescription());
		responseDTO.setPrice(savedProduct.getPrice());
		responseDTO.setQuantity(savedProduct.getQuantity());
		responseDTO.setCategory(savedProduct.getCategory());
		responseDTO.setCreatedAt(savedProduct.getCreatedAt());

		return responseDTO;
	}

	public List<ProductResponseDTO> getAllProducts() {

		// Step 1: Fetch all products from database
		List<Product> products = productRepository.findAll();

		// Step 2: Create a list to store response DTOs
		List<ProductResponseDTO> responseList = new ArrayList<>();

		// Step 3: Convert each Product entity into Response DTO
		for (Product product : products) {

			ProductResponseDTO responseDTO = new ProductResponseDTO();

			responseDTO.setId(product.getId());
			responseDTO.setName(product.getName());
			responseDTO.setDescription(product.getDescription());
			responseDTO.setPrice(product.getPrice());
			responseDTO.setQuantity(product.getQuantity());
			responseDTO.setCategory(product.getCategory());
			responseDTO.setCreatedAt(product.getCreatedAt());

			responseList.add(responseDTO);
		}

		// Step 4: Return all products
		return responseList;
	}

	public ProductResponseDTO getProductById(Long id) {

		// Step 1: Find product by ID
		Optional<Product> optionalProduct = productRepository.findById(id);

		// Step 2: Check whether product exists
		if (optionalProduct.isEmpty()) {
			throw new RuntimeException("Product not found with ID: " + id);
		}

		// Step 3: Get the actual Product entity
		Product product = optionalProduct.get();

		// Step 4: Convert Entity into Response DTO
		ProductResponseDTO responseDTO = new ProductResponseDTO();

		responseDTO.setId(product.getId());
		responseDTO.setName(product.getName());
		responseDTO.setDescription(product.getDescription());
		responseDTO.setPrice(product.getPrice());
		responseDTO.setQuantity(product.getQuantity());
		responseDTO.setCategory(product.getCategory());
		responseDTO.setCreatedAt(product.getCreatedAt());

		return responseDTO;
	}
	
	public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {

	    // Step 1: Find the existing product
	    Optional<Product> optionalProduct = productRepository.findById(id);

	    // Step 2: Check whether product exists
	    if (optionalProduct.isEmpty()) {
	        throw new RuntimeException("Product not found with ID: " + id);
	    }

	    // Step 3: Get the existing product
	    Product product = optionalProduct.get();

	    // Step 4: Update product details
	    product.setName(requestDTO.getName());
	    product.setDescription(requestDTO.getDescription());
	    product.setPrice(requestDTO.getPrice());
	    product.setQuantity(requestDTO.getQuantity());
	    product.setCategory(requestDTO.getCategory());

	    // Step 5: Save updated product
	    Product updatedProduct = productRepository.save(product);

	    // Step 6: Convert Entity into Response DTO
	    ProductResponseDTO responseDTO = new ProductResponseDTO();

	    responseDTO.setId(updatedProduct.getId());
	    responseDTO.setName(updatedProduct.getName());
	    responseDTO.setDescription(updatedProduct.getDescription());
	    responseDTO.setPrice(updatedProduct.getPrice());
	    responseDTO.setQuantity(updatedProduct.getQuantity());
	    responseDTO.setCategory(updatedProduct.getCategory());
	    responseDTO.setCreatedAt(updatedProduct.getCreatedAt());

	    return responseDTO;
	}
	public void deleteProduct(Long id) {

	    // Step 1: Check whether product exists
	    if (!productRepository.existsById(id)) {
	        throw new RuntimeException("Product not found with ID: " + id);
	    }

	    // Step 2: Delete product
	    productRepository.deleteById(id);
	}

}