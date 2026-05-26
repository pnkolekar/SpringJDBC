package com.msedcl.main.service;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.msedcl.main.Entity.ProductEntity;
import com.msedcl.main.Entity.Repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	
	private ProductRepository proSerice;

	
	public ProductServiceImpl(ProductRepository proSerice) {
		super();
		this.proSerice = proSerice;
	}

	@Override
	public ProductEntity addNewProduct(ProductEntity pe) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProductEntity getProductByName(String name) {
		// TODO Auto-generated method stub
		return proSerice.getProductByName(name);
	}

}
