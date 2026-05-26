package com.msedcl.main.Entity.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.msedcl.main.Entity.ProductEntity;

@Repository
public class ProductRepositoryImpl implements ProductRepository {
	private JdbcTemplate jdbcTemp;
	public ProductRepositoryImpl(JdbcTemplate jdbcTemp) {
		super();
		this.jdbcTemp = jdbcTemp;
	}

	private static final String GET_PRODUCT_BY_NAME="SELECT * from product_details"
			+ " where product_name=?";
	

	@Override
	public ProductEntity addNewProduct(ProductEntity pe) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ProductEntity getProductByName(String name) {
		// getting using spring jdbc
		return jdbcTemp.queryForObject(GET_PRODUCT_BY_NAME,
				(rs,row) -> new ProductEntity(rs.getInt(1),rs.getString(2),rs.getInt(3)),
				 name);
	}

}
