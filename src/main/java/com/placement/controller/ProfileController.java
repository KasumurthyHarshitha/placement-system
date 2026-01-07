package com.placement.controller;

import com.placement.model.User;
import com.placement.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/editProfile")
    public String editProfile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        return "edit-profile";
    }

    @PostMapping("/updateProfile")
    public String updateProfile(User updatedUser, HttpSession session) {
        User sessionUser = (User) session.getAttribute("user");

        if (sessionUser == null) {
            return "redirect:/login";
        }

        sessionUser.setName(updatedUser.getName());
        sessionUser.setPhone(updatedUser.getPhone());
        sessionUser.setSkills(updatedUser.getSkills());
        sessionUser.setEducation(updatedUser.getEducation());

        userRepository.save(sessionUser);
        session.setAttribute("user", sessionUser);

        return "redirect:/profile";
    }
}
