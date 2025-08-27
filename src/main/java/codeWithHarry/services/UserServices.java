package codeWithHarry.services;

import java.util.List;

import codeWithHarry.entity.User;

public interface UserServices {

	User createUser(User user);

	User updateUser(User user, Integer userId);

	User getSingleUser(Integer userId);

	List<User> getAllUsers();

	void deleteUser(Integer userId);
	User login(String emailId, String password);
}
