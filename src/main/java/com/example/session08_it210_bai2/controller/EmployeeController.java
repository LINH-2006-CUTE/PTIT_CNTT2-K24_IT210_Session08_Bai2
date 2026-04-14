package com.example.session08_it210_bai2.controller;

import com.example.session08_it210_bai2.model.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hr")
public class EmployeeController {

    @GetMapping("/employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee";
    }

    @PostMapping("/employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "employee";
        }

        return "redirect:/hr/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success.html";
    }
}