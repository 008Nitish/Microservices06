package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class AvoutController {
 public String about(Model model){
	model.addAttribute("titile","contact");
	model.addAttribute("Message","This school was estavlished in 1990.");
	return"dashboard";
	
}
}
