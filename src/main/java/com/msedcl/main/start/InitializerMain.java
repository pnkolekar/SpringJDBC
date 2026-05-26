package com.msedcl.main.start;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.Entity.ProductEntity;
import com.msedcl.main.service.ProductService;
import com.msedcl.main.service.ProductServiceImpl;


public class InitializerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


AnnotationConfigApplicationContext appConteex = 
		new AnnotationConfigApplicationContext("com.msedcl.main");

ProductService empSrevice = appConteex.getBean(ProductServiceImpl.class);
System.out.println("Search by name=");
Scanner scanner = new Scanner(System.in);
String nm = scanner.next();

	ProductEntity pe= empSrevice.getProductByName(nm);
	
	System.out.println("Product = "+pe);

	}

}
