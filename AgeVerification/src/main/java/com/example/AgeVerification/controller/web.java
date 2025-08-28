package com.example.AgeVerification.controller;


import com.example.AgeVerification.model.AgeVeri;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class web {

    @GetMapping("/")
    public String showForm(Model model){
        model.addAttribute("form",new AgeVeri());
        return "index";
    }

    @PostMapping("/Check")

    public String checkAge(@Valid @ModelAttribute("form") AgeVeri form, BindingResult result, Model model){
        if(result.hasErrors()){
            return "index";
        }
        int age = form.getAge();
        boolean allowed = age >=16;

        model.addAttribute("age", age);
        model.addAttribute("allowed",allowed);

        return "result";
    }

}
