package codeWithHarry.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "userRegister2025")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;

	private String name;
	private String dob;
	private String city;
	private String higerQulification;
	@Column(length = 10, nullable = false)
	private String phoneNumber;
	private String emailId;
	private String password;
	private String pinCode;
	private String country;

}
