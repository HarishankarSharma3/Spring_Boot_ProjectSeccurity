package codeWithHarry.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import codeWithHarry.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {

	 
    User findByEmailIdAndPassword(String emailId, String password);
    User findByEmailId(String emailId);
}
