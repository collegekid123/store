package com.example.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller //Controller in MVC model
public class HomeController {
    @Value("${spring.application.name}")
    private String appName;
    @RequestMapping("/") // when the user navigates to that url of the website, the website calls this method
    public String index() {
        System.out.println(appName);
        return "index.html";
    }

}
