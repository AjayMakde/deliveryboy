package com.deliveryboy.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliveryboy.service.KafkaService;

@RestController 
@RequestMapping("/api/location")
public class LocationController {

    private final KafkaService kafkaService;

    LocationController(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }

    @PostMapping ("/update")
    public ResponseEntity<?> updateLocation(){
         for(int i=0;i<=200000;i++){
        this.kafkaService.updateLocation("( "+Math.round(Math.random()*100)+" , "+Math.round(Math.random()*100)+" )");
         }
        return new ResponseEntity<>(Map.of("message", "Location updated."), HttpStatus.OK);

    }

}
