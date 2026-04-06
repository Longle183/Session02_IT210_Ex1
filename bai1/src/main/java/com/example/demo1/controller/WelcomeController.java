package com.example.demo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {
    @GetMapping("/welcome")
    public String welcome(Model model) {
        model.addAttribute("employeeName", "Nguyễn Văn A"); // Hoặc dữ liệu bất kỳ
        return "welcome"; // Tên file JSP
    }
}