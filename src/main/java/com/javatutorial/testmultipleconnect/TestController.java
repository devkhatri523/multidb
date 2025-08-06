package com.javatutorial.testmultipleconnect;

import com.javatutorial.testmultipleconnect.service.CompareService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")

public class TestController {
    @Autowired
    CompareService compareService;
    @GetMapping
    public void test(){
        compareService.saveData();
    }
}
