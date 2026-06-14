package com.ezay.bank.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {
    @GetMapping("/welcome")
    public String Welcome(){
        return "Welcome (spring security)";
    }
}
