package com.mka.hibernate_crud_operation_with_mySql.controller;

import com.mka.hibernate_crud_operation_with_mySql.dao.CustomerDao;
import com.mka.hibernate_crud_operation_with_mySql.entity.Customer;

public class GetCustomerByIdController {
	public static void main(String[] args) {
		Customer customer=new CustomerDao().getCustomerById(501);
		
		if(customer != null) {
			System.out.println(customer);
		}
		else {
			System.out.println("Customer id is not found .");
		}
		
	}
}
