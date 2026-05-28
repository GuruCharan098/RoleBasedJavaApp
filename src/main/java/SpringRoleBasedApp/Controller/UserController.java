package SpringRoleBasedApp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class UserController {

	@GetMapping("/user/dashboard")
	public String userPage(Authentication auth) {
		return "user";
	}
}