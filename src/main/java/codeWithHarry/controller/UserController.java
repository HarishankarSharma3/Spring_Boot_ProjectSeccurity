package codeWithHarry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import codeWithHarry.entity.User;
import codeWithHarry.services.UserServices;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

	@Autowired
	private UserServices services;

	@PostMapping("/")
	public ResponseEntity<User> createUserr(@RequestBody User user) {
		User createdUsrr = services.createUser(user);
		return new ResponseEntity<User>(createdUsrr, HttpStatus.CREATED);

	}

	@PutMapping("/{userId}")
	public ResponseEntity<User> updateUserrr(@RequestBody User user, @PathVariable Integer userId) {
		User updatedUser = services.updateUser(user, userId);

		return new ResponseEntity<User>(updatedUser, HttpStatus.OK);
	}

	@GetMapping("/{userId}")
	public ResponseEntity<User> getSingleUser(@PathVariable Integer userId) {
		User singleUser = services.getSingleUser(userId);
		return new ResponseEntity<User>(singleUser, HttpStatus.OK);
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<User> getDeleteUser(@PathVariable Integer userId) {
		services.deleteUser(userId);
		return new ResponseEntity<User>( HttpStatus.OK);
	}

	@GetMapping("/")
	public ResponseEntity<List<User>> getALlUser() {
		List<User> allUsers = services.getAllUsers();

		return new ResponseEntity<List<User>>(allUsers, HttpStatus.OK);

	}

}
