package com.placement.controller;

import com.placement.model.User;
import com.placement.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        @RequestParam String role,
                        HttpSession session,
                        Model model) {

        User user = userRepository.findByEmailAndPassword(email, password);

        if (user == null || !user.getRole().equals(role)) {
            model.addAttribute("error", "Invalid credentials or role");
            return "login";
        }

        session.setAttribute("user", user);
        session.setAttribute("role", user.getRole());

        if ("admin".equals(role)) {
            return "redirect:/admin/dashboard";
        } else {
            return "redirect:/student/dashboard";
        }
    }
}
