package com.mka.hibernate_crud_operation_with_mySql.dao;

import com.mka.hibernate_crud_operation_with_mySql.entity.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CustomerDao {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("hibernate");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	public Customer saveCustomerDao(Customer customer) {
		if(customer == null) {
			return null;
		}
		et.begin();
		em.persist(customer);
		et.commit();
		
		return customer;
	}
	
	public Customer getCustomerById(int id) {
		return em.find(Customer.class, id);
	}
	public Customer UpdateCustomerById(int id, String password) {
		Customer customer = getCustomerById(id);
		if(customer == null) {
			return null;
		}
		
		et.begin();
		customer.setPassword(password);
		em.merge(customer);
		et.commit();
	
		return customer;
	}
	
	public boolean DeleteCustomerById(int id) {
		Customer customer=getCustomerById(id);
		
		if(customer == null) {
			return false;
		}
		et.begin();
		em.remove(customer);
		et.commit();
		
		return true;
	}
}
