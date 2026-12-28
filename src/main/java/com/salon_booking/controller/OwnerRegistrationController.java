package com.salon_booking.controller;

//import ch.qos.logback.core.model.Model;
import com.salon_booking.dto.OwnerRegistrationRequest;
import com.salon_booking.service.OwnerService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class OwnerRegistrationController {

    private final OwnerService ownerService;
    public OwnerRegistrationController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @GetMapping("/signup/owner")
    public String signupOwner(Model model) {
        model.addAttribute("message",
                "Sign up owner!");
        return "owner-signup";
    }


    @PostMapping("/signup/owner")
    public String registerSaloon(
            @Valid @ModelAttribute OwnerRegistrationRequest request,
            BindingResult bindingResult,
            Model model){


        if(bindingResult.hasErrors()){
            model.addAttribute("error", "Please enter valid registration details.");
            return "owner-signup";
        }

        try{
            ownerService.registerOwner(request);
        } catch(IllegalArgumentException | DataIntegrityViolationException ex){
            model.addAttribute("error",
                    ex instanceof DataIntegrityViolationException
                            ? "An account with these details already exists."
                            : ex.getMessage());
            return "owner-signup";
        }

        return "redirect:/login/customer?registered";
    }
}