package com.pes.smartpackagedelivery.controller;

import com.pes.smartpackagedelivery.model.Package;
import com.pes.smartpackagedelivery.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PackageController {

    private final PackageService packageService;

    @Autowired
    public PackageController(PackageService packageService) {
        this.packageService = packageService;
    }

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("packages", packageService.getAllPackages());
        model.addAttribute("package", new Package());
        return "index";
    }

    @PostMapping("/save")
    public String savePackage(@ModelAttribute("package") Package pkg, RedirectAttributes redirectAttributes) {
        try {
            packageService.savePackage(pkg);
            redirectAttributes.addFlashAttribute("successMessage", "Package registered successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/";
    }
}
