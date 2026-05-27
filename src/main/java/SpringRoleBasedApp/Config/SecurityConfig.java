package SpringRoleBasedApp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
public class SecurityConfig {
          @Bean
          public SecurityFilterChain  filterChain(HttpSecurity http) throws Exception {
        	  http
        	  .authorizeHttpRequests(auth -> auth
        			  .requestMatchers("/login", "/register").permitAll()
        			  .requestMatchers("/admin").hasRole("ADMIN")
        			  .requestMatchers("/user").hasRole("USER")
        			  .anyRequest().authenticated())  
        	  .formLogin(form -> form.loginPage("/login")
        			  .defaultSuccessUrl("/home", true)
        			  .permitAll())
        	  
        	  .logout( out -> out.logoutSuccessUrl("/login")
        			  .permitAll());
        	  
        	  return http.build();
          }
          
          @Bean
          public PasswordEncoder passwordEncoder() {
        	  return new BCryptPasswordEncoder();
          }
}
