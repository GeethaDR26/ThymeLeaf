package com.geetha.learn.thymeleaf;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;




@Controller
public class Control {
    @GetMapping("/getpage")
    public String send() {
        return "welcome";
    }

}

