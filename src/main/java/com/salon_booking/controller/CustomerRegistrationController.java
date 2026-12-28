package com.salon_booking.controller;

import com.salon_booking.dto.CustomerRegistrationRequest;
import com.salon_booking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CustomerRegistrationController {

    private final CustomerService customerService;

    public CustomerRegistrationController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/signup/customer")
    public String signupCustomer(Model model) {
        model.addAttribute("message",
                "Sign up customer!");
        return "customer-signup";
    }

    @PostMapping("/signup/customer")
    public String registerCustomer(
            @Valid @ModelAttribute CustomerRegistrationRequest request,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("error", "Please enter valid registration details.");
            return "customer-signup";
        }

        try {
            customerService.registerCustomer(request);
        } catch (IllegalArgumentException | DataIntegrityViolationException ex) {
            model.addAttribute("error",
                    ex instanceof DataIntegrityViolationException
                            ? "An account with these details already exists."
                            : ex.getMessage());
            return "customer-signup";
        }

        return "redirect:/login/customer?registered";
    }
}


