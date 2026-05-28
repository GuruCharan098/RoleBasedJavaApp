package SpringRoleBasedApp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class AdminController {

	@GetMapping("/admin/dashboard")
	public String adminPage(Authentication auth) {
		return "admin";
	}
}