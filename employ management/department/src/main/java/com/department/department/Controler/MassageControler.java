package com.department.department.Controler;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class MassageControler {

    @Value("${spring.boot.massage}")
    private String massage;

    @GetMapping("/massage")
    public String getMassage() {
        return massage;
    }

}
