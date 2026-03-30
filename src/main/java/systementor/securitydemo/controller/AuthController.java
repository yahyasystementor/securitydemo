package systementor.securitydemo.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import systementor.securitydemo.model.AppUser;
import systementor.securitydemo.model.RegisterForm;
import systementor.securitydemo.service.InMemoryUserStore;

@Controller
public class AuthController {

    private final InMemoryUserStore userStore;
    private final PasswordEncoder passwordEncoder;

    public AuthController(InMemoryUserStore userStore, PasswordEncoder passwordEncoder) {
        this.userStore = userStore;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute RegisterForm registerForm, RedirectAttributes redirectAttributes) {

        if (userStore.existsByUsername(registerForm.getUsername())) {
            redirectAttributes.addFlashAttribute("error", "user already exists");
            return "redirect:/register";
        }

        String role = registerForm.getRole();
        if (role == null || role.isBlank()) {
            role = "USER";
        }

        AppUser newUser = new AppUser(
                registerForm.getUsername(),
                passwordEncoder.encode(registerForm.getPassword()),
                role
        );

        userStore.addUser(newUser);
        redirectAttributes.addFlashAttribute("message", "account created");
        return "redirect:/login";

    }



}
