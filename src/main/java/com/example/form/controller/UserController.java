package com.example.form.controller;

import com.example.form.model.User;
import com.example.form.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
//@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;


    @GetMapping({"/", ""})
    public String showForm() {
        return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@RequestParam String firstname, @RequestParam String lastname, @RequestParam int age,
                             @RequestParam String occupation) {
        User user = userService.getUser(firstname, lastname, age, occupation);
//        user.addAttribute("message", "Form submitted successfully!");
        return "submit";
    }
}
