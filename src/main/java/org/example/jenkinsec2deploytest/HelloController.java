package org.example.jenkinsec2deploytest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 민경수
 * @description hello controller
 * @since 2026.02.26
 **********************************************************************************************************************/
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

}