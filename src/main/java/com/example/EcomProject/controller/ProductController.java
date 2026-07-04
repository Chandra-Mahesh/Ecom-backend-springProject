package com.example.EcomProject.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.EcomProject.model.Product;
import com.example.EcomProject.service.ProductService;


@RestController
@RequestMapping("/api")

public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@RequestMapping("/")
	public  String greet() {
		return "Welcome to the Ecom Homepage";
	}
	
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProducts() {
		
	   return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
	}
	
	@PostMapping("/products")
	public ResponseEntity<?> addProduct(@RequestPart Product product, 
			@RequestPart MultipartFile imageFile) {
		
		try {
			Product product1 = service.addProduct(product, imageFile);
			return new ResponseEntity<>(product1, HttpStatus.CREATED);
		}
		
		catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
			} 
	
	@GetMapping("/products/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		Product product = service.getProductById(id);
		if(product != null) {
		return new ResponseEntity<>(product, HttpStatus.FOUND);
		}
		else {
			return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
		@GetMapping("/product/{productid}/image")
		public ResponseEntity<byte[]> getimagebyProductid(@PathVariable int productid){
			
			Product product = service.getProductById(productid);
			byte[] imageFile= product.getImageData();
			
			return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
					.body(imageFile);	
	}
		@PutMapping("/product/{id}")
		public ResponseEntity<String> updateproduct(@PathVariable int id,@RequestPart Product product, 
			@RequestPart MultipartFile imageFile ){
			
		  Product product2 = null;
		  try {
			product2 = service.updateProduct(id, product, imageFile);
		  } catch (IOException e) {
		//	  return new ResponseEntity<>("Failed to update", HttpStatus.BAD_GATEWAY);
			e.printStackTrace();
		  }
		  if(product2 != null) {
			  return new ResponseEntity<>("updated", HttpStatus.OK);
		  }
		  else {
			  return new ResponseEntity<>("Failed to update", HttpStatus.BAD_GATEWAY);
		  }
		}
		
		@DeleteMapping("/product/{id}")
		public ResponseEntity<String> DeleteProduct(@PathVariable int id){
			
			Product product = service.getProductById(id);
			if(product != null) {
				return new ResponseEntity<>("Deleted the product", HttpStatus.FOUND);
			}
			else {
				return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
			}
			
		}
		@GetMapping("/products/search")
		public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
			
			List<Product> products= service.searchProducts(keyword);
			System.out.println("Searching with "+ keyword);	
			return new ResponseEntity<>(products, HttpStatus.OK);
		}
}
