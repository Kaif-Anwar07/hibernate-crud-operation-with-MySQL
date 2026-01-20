package com.mka.hibernate_crud_operation_with_mySql.controller;

import com.mka.hibernate_crud_operation_with_mySql.dao.CustomerDao;
import com.mka.hibernate_crud_operation_with_mySql.entity.Customer;

public class UpdateCustomer {
	public static void main(String[] args) {
		Customer customer=new CustomerDao().UpdateCustomerById(501, "Drake321");
	
		if(customer !=null) {
			System.out.println("customer data updated");
		}
		else {
			System.out.println("customer id not found");
		}
	}
}
