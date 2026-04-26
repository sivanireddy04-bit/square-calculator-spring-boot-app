package com.example.square_calculator.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/square")
@CrossOrigin(origins = "*")
public class SquareController {

    @GetMapping("/area")
    public double calculateArea(@RequestParam double side) {
        return side * side;
    }
}