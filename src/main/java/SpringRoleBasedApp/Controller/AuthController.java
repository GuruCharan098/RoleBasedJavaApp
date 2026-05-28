package SpringRoleBasedApp.Controller;

import SpringRoleBasedApp.Entity.UserEntity;
import SpringRoleBasedApp.Service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // login page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // show register page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // handle sign-up form
    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserEntity user) {

        userService.registerUser(user);

        return "redirect:/login";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}