package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welecomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to spring boot world program code orggtt45522222" +
                "ghvhvyhbbnbn nbnbtyutghhvhvvhvhvhvhyuftytvhgjil;";
    }

}
