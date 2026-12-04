package com.deliveryboy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController 
@RequestMapping ("/api/v1")
public class healthCheckController {

@GetMapping("/url")
public String getMethodName() {
    return "DeliveryBoy Context working fine.....";
}



}
