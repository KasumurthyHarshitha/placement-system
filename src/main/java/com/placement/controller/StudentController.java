package com.placement.controller;

import com.placement.model.Application;
import com.placement.model.Company;
import com.placement.model.User;
import com.placement.repository.ApplicationRepository;
import com.placement.repository.CompanyRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final CompanyRepository companyRepository;
    private final ApplicationRepository applicationRepository;

    public StudentController(CompanyRepository companyRepository,
                             ApplicationRepository applicationRepository) {
        this.companyRepository = companyRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("companies", companyRepository.findAll());
        model.addAttribute("applications",
                applicationRepository.findByUserId(user.getId()));
        return "student-dashboard";
    }

    @GetMapping("/apply/{id}")
    public String applyPage(@PathVariable Long id, Model model) {
        model.addAttribute("company", companyRepository.findById(id).orElse(null));
        return "apply";
    }

    @PostMapping("/apply")
    public String apply(@RequestParam Long companyId,
                        HttpSession session) {

        User user = (User) session.getAttribute("user");
        Company company = companyRepository.findById(companyId).orElse(null);

        Application app = new Application();
        app.setApplicantName(user.getName());
        app.setEmail(user.getEmail());
        app.setCompany(company.getName());
        app.setStatus("APPLIED");
        app.setUser(user);

        applicationRepository.save(app);
        return "redirect:/thankyou";
    }
}
