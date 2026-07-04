package com.example.EcomProject.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.EcomProject.model.Product;
import com.example.EcomProject.repo.ProductRepo;




@Service
public class ProductService {
	
    @Autowired
	private ProductRepo repo;
    
	public List<Product> getAllProducts(){
		
		return repo.findAll();
	}

	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		// TODO Auto-generated method stub
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}

	public Product getProductById(int id) {
		
		return repo.findById(id).orElse(new Product());
	}

	public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
		// TODO Auto-generated method stub
		product.setImageData(imageFile.getBytes());
		product.setImageType(imageFile.getContentType());
		product.setImageName(imageFile.getOriginalFilename());
		return repo.save(product);
	}
	
	public void DeleteProduct(int id) {
		 repo.deleteById(id);
	}

	public List<Product> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return repo.searchProducts(keyword);
	}
}

