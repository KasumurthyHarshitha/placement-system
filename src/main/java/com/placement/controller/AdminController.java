package com.placement.controller;

import com.placement.model.Application;
import com.placement.model.Company;
import com.placement.repository.ApplicationRepository;
import com.placement.repository.CompanyRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CompanyRepository companyRepository;
    private final ApplicationRepository applicationRepository;

    public AdminController(CompanyRepository companyRepository,
                           ApplicationRepository applicationRepository) {
        this.companyRepository = companyRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/add-company")
    public String addCompany() {
        return "add-company";
    }

    @PostMapping("/add-company")
    public String saveCompany(@RequestParam String name,
                              @RequestParam String position,
                              @RequestParam String description) {

        Company company = new Company();
        company.setName(name);
        company.setPosition(position);
        company.setDescription(description);

        companyRepository.save(company);
        return "redirect:/admin/companies";
    }

    @GetMapping("/companies")
    public String viewCompanies(Model model) {
        model.addAttribute("companies", companyRepository.findAll());
        return "admin-companies";
    }

    @GetMapping("/delete-company/{id}")
    public String deleteCompany(@PathVariable Long id) {
        companyRepository.deleteById(id);
        return "redirect:/admin/companies";
    }

    @GetMapping("/applications")
    public String viewApplications(Model model) {
        model.addAttribute("applications", applicationRepository.findAll());
        return "admin-applications";
    }

    @PostMapping("/update-status")
    public String updateStatus(@RequestParam Long appId,
                               @RequestParam String status) {

        Application app = applicationRepository.findById(appId).orElse(null);
        if (app != null) {
            app.setStatus(status);
            applicationRepository.save(app);
        }
        return "redirect:/admin/applications";
    }
}
