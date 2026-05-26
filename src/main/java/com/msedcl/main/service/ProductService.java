package com.msedcl.main.service;

import com.msedcl.main.Entity.ProductEntity;

public interface ProductService {
	ProductEntity addNewProduct(ProductEntity pe);
	ProductEntity getProductByName(String name);

}
