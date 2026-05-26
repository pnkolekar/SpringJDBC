package com.msedcl.main.configurartion;

import java.sql.DriverManager;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class SpringConfiguration {
		public SpringConfiguration () {
			// TODO Auto-generated method stub
			System.out.println("defualt ctor - spring");

		}
		
		@Bean
	JdbcTemplate getJDBCtemplate() {
		System.out.println("getJDBCtemplate ccalled - spring");
DriverManagerDataSource datasrc = new DriverManagerDataSource();
datasrc.setUrl("jdbc:mysql://localhost:3306/hibernate_db");
datasrc.setUsername("root");
datasrc.setPassword("root123");
datasrc.setDriverClassName("com.mysql.cj.jdbc.Driver");

JdbcTemplate jdbcTemp = new JdbcTemplate(datasrc);
return jdbcTemp;

		
	}
	
}
