package com.anoop.ResController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anoop.Config.AppConstant;
import com.anoop.Config.AppProperties;

@RestController
public class home {
   
    @Autowired
    private AppProperties appProperties;


    @GetMapping("/")
    public String homePage(){
        return appProperties.getMessage().get(AppConstant.WELCOME_MSG_KEY);
    }

    @GetMapping("greet")
    public String greetPage(){
        return appProperties.getName().get("first") + appProperties.getMessage().get("greet");
    }
}
