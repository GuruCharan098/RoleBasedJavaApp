package SpringRoleBasedApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import SpringRoleBasedApp.Entity.UserEntity;
import SpringRoleBasedApp.Repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public UserEntity registerUser(UserEntity user) {

	    user.setPassword(passwordEncoder.encode(user.getPassword()));

	    if (user.getRole() == null) {
	        user.setRole("USER");
	    }

	    return userRepository.save(user);
	}
	
//	public UserEntity saveUser(UserEntity user) {
//		user.setPassword(passwordEncoder.encode(user.getPassword()));
//		return userRepository.save(user);
//	}

	public List<UserEntity> getAllUsers() {
		return userRepository.findAll();
	}
}