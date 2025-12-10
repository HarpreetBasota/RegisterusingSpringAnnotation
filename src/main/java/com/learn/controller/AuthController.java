package com.learn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.learn.model.User;
import com.learn.service.UserService;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    //  HOME: redirect directly to registration 

    @GetMapping("/")
    public String home() {
        return "redirect:/register";
    }

    // ---------- REGISTER ----------

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";   // /WEB-INF/views/register.jsp
    }

    @PostMapping("/register")
    public String handleRegister(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName")  String lastName,
            @RequestParam("username")  String username,
            @RequestParam("password")  String password,
            Model model) {

        User user = new User(firstName, lastName, username, password);

        boolean registered = userService.register(user);

        if (!registered) {
            model.addAttribute("error", "Username already exists. Please choose another one.");
            return "register";
        }

        return "redirect:/login";
    }

    // ---------- LOGIN ----------

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";  // /WEB-INF/views/login.jsp
    }

    @PostMapping("/login")
    public String handleLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        boolean valid = userService.login(username, password);

        if (!valid) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }

        model.addAttribute("username", username);
        return "welcome";  // /WEB-INF/views/welcome.jsp
    }
}
