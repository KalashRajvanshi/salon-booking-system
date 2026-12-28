package com.salon_booking.controller;



import com.salon_booking.service.CustomerLoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class CustomerLoginController {

    CustomerLoginService customerLoginService;

    public CustomerLoginController(
            CustomerLoginService customerLoginService) {
        this.customerLoginService = customerLoginService;
    }

    @GetMapping("/login/customer")
    public String loginCustomer(Model model) {
        model.addAttribute("message",
                "Login customer!");
        return "customer-login";
    }

    @PostMapping("/login/customer")
    public String loginCustomer(
            @RequestParam String identifier,
            @RequestParam String password,

            Model model){

        boolean valid = customerLoginService.validateLogin(identifier,password);

        if(valid){
            return "customer-dashboard";
        }

        model.addAttribute("error", "Invalid email/phone or password");
        return "customer-login";
    }

}
