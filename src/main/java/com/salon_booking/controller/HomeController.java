package com.salon_booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("message",
                "Book your favourite salon services!");

        return "index";
    }

    @GetMapping("/signup/customer")
    public String signupCustomer(Model model) {
        model.addAttribute("message",
                "Sign up customer!");
        return "customer-signup";
    }

    @GetMapping("/signup/owner")
    public String signupOwner(Model model) {
        model.addAttribute("message",
                "Sign up owner!");
        return "owner-signup";
    }

    @GetMapping("/login/customer")
    public String loginCustomer(Model model) {
        model.addAttribute("message",
                "Login customer!");
        return "customer-login";
    }

    @GetMapping("/login/owner")
    public String loginOwner(Model model) {
        model.addAttribute("message",
                "Login owner!");
        return "owner-login";
    }

}