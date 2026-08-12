package com.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.config.Config;
import com.entity.Product;

public class ContextClass {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
		
//		insert(jdbcTemplate);
		
//		update(jdbcTemplate);
		
//		delete(jdbcTemplate);
		
//		selectById(jdbcTemplate);
		
//		selectAll(jdbcTemplate);
		
	}

	private static void selectAll(JdbcTemplate jdbcTemplate) {
		List<Product> list = jdbcTemplate.query("select * from products", 
				(rs,rowNum)-> new Product(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
		System.out.println(list);
	}

	private static void selectById(JdbcTemplate jdbcTemplate) {
		Product product = jdbcTemplate.queryForObject("select * from products where product_id=?",new RowMapper<Product>() {

			@Override
			public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
				return new Product(rs.getInt(1),rs.getString(2),rs.getDouble(3));
			}
			
		},1);
		
		System.out.println(product);
	}

	private static void delete(JdbcTemplate jdbcTemplate) {
		jdbcTemplate.update("delete from products where product_id=?",6);
		
		System.out.println("deleted...");
	}

	private static void update(JdbcTemplate jdbcTemplate) {
		jdbcTemplate.update("update products set price=? where product_id=?",100,6);
		
		System.out.println("updated...");
	}

	private static void insert(JdbcTemplate jdbcTemplate) {
		jdbcTemplate.update("insert into products values(?,?,?)",6,"Bottle",59);
		
		System.out.println("Inserted...");
	}
}
