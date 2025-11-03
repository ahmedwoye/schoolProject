package com.example.schoolProject.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
 public class SchoolController {




        @GetMapping("/index")
        public String helloPage(Model model) {
            model.addAttribute("name", "Spring Boot User");
            return "index"; // looks for index.html in /templates/
        }
    }