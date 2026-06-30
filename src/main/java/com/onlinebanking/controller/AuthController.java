package com.onlinebanking.controller;

import com.onlinebanking.dto.RegistrationDto;
import com.onlinebanking.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String logout, Model model) {
        if (error != null) model.addAttribute("error", "Invalid username or password. Please try again.");
        if (logout != null) model.addAttribute("message", "Logged out successfully.");
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registration", new RegistrationDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("registration") RegistrationDto dto,
                           RedirectAttributes ra, Model model) {
        try {
            authService.registerCustomer(dto);
            ra.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/auth/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("registration", dto);
            return "auth/register";
        }
    }

    @GetMapping("/forgot-password")
    public String forgotPassword() { return "auth/forgot-password"; }
}
