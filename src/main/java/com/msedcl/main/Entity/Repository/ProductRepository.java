package com.msedcl.main.Entity.Repository;

import com.msedcl.main.Entity.ProductEntity;

public interface ProductRepository {

	ProductEntity addNewProduct(ProductEntity pe);
	ProductEntity getProductByName(String name);
}


