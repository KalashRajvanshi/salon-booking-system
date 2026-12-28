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







    @GetMapping("/login/owner")
    public String loginOwner(Model model) {
        model.addAttribute("message",
                "Login owner!");
        return "owner-login";
    }

//    @GetMapping("/customer/dashboard")
//    public String customerDashboard(Model model) {
//        model.addAttribute("message",
//                "Customer Dashboard!");
//        return "customer-dashboard";
//    }

//    @GetMapping("/owner/dashboard")
//    public String ownerDashboard(Model model) {
//        model.addAttribute("message",
//                "Owner Dashboard!");
//        return "owner-dashboard";
//    }

}