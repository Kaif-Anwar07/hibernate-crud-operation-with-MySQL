package com.mka.hibernate_crud_operation_with_mySql.controller;

import com.mka.hibernate_crud_operation_with_mySql.dao.CustomerDao;

public class DeleteCustomerByIdController {
	public static void main(String[] args) {
		Boolean x = new CustomerDao().DeleteCustomerById(501);

		if (x == true) {
			System.out.println("Deleted...");
		} else {
			System.out.println("Given id not found.");
		}
	}
}
