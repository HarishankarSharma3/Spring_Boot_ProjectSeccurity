package codeWithHarry.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import codeWithHarry.entity.User;
import codeWithHarry.repo.UserRepo;
import codeWithHarry.services.UserServices;

@Service
public class UserServiceImpl implements UserServices {

	@Autowired
	private UserRepo repo;

	@Override
	public User createUser(User user) {
		User createduser = repo.save(user);
		return createduser;
	}

	@Override
	public User updateUser(User user, Integer userId) {
		User usr = repo.findById(userId).orElseThrow(() -> new RuntimeException("UserId not found" + userId));
		usr.setName(user.getName());
		usr.setDob(user.getDob());
		usr.setCity(user.getCity());
		usr.setHigerQulification(user.getHigerQulification());
		usr.setPhoneNumber(user.getPhoneNumber());
		usr.setEmailId(user.getEmailId());
		usr.setPassword(user.getPassword());
		usr.setPinCode(user.getPinCode());
		usr.setCountry(user.getCountry());
		User updatedUser = repo.save(usr);
		return updatedUser;
	}

	@Override
	public User getSingleUser(Integer userId) {
		User getSingleUserrr = repo.findById(userId)
				.orElseThrow(() -> new RuntimeException("User Id not found" + userId));
		return getSingleUserrr;
	}

	@Override
	public List<User> getAllUsers() {
		List<User> list = repo.findAll();
		return list;
	}

	@Override
	public void deleteUser(Integer userId) {
		User deleted = repo.findById(userId).orElseThrow(() -> new RuntimeException("UserId not found" + userId));
		repo.delete(deleted);

	}

	@Override
	public User login(String emailId, String password) {
		User byEmailId = repo.findByEmailId(emailId);
		return byEmailId;
	}

}
