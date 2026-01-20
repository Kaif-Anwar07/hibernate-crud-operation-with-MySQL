package com.mka.hibernate_crud_operation_with_mySql.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter


@Entity
public class Customer {
	@Id
	private int id;
	private String name;
	@Column(unique = true,nullable=false)
	private String email;
	private String password;
	private String address;
}
