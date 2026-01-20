package com.mka.hibernate_crud_operation_with_mySql.controller;

import com.mka.hibernate_crud_operation_with_mySql.dao.CustomerDao;
import com.mka.hibernate_crud_operation_with_mySql.entity.Customer;

public class InsertCustomerController {
	public static void main(String[] args) {
		CustomerDao dao=new CustomerDao();
		
		Customer customer = new Customer();
		customer.setId(501);
		customer.setName("Drake");
		customer.setEmail("Drake@gmail.com");
		customer.setPassword("Drake123");
		customer.setAddress("New York");
		
		dao.saveCustomerDao(customer);
	}
}
