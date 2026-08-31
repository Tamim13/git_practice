package com.tam.practice.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homecontroller {

@GetMapping("/")
public String HelloController()
{
    return "hi this tamim - version 2 is live!";
}

}
