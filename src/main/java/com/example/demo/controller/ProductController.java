package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping(produces = "application/json")
        public String getProduct() {
        System.out.println("getProduct called");
            return "{\"name\":\"Sample Product\",\"price\":100}";
        }
}
