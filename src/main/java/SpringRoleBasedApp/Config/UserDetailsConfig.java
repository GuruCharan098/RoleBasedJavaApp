package SpringRoleBasedApp.Config;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import SpringRoleBasedApp.Repository.*;
import SpringRoleBasedApp.Entity.*;
@Service 
public class UserDetailsConfig implements UserDetailsService{
	
      private final UserRepository repo;
      
      public UserDetailsConfig(UserRepository repo) {
    	  this.repo = repo;
      }

	  @Override
	  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		  UserEntity user = repo.findByUsername(username)
				  .orElseThrow(()-> new UsernameNotFoundException("User not found"));
		  
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	  } 
}
