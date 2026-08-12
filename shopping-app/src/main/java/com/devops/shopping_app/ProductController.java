package com.devops.shopping_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/")
    public String home() {
        return "Shopping App CI/CD Pipeline is working successfully!";
    }
}