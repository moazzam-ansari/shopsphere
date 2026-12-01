package com.shopsphere.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/getDerveloperDetails")
    public String getDeveloperDetails() {
        return "Moazzam Ansari";
    }
}
