//package com.example.demo.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//
//@Controller
//public class StrudentController {
//	@GetMapping("/student")
//		public String student(Model, model){
//			
//		}
//}
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {

    @GetMapping("/student")
    public String student(Model model) {

        model.addAttribute("title", "Student Details");
        model.addAttribute("name", "Nitish Pandey");
        model.addAttribute("rollNo", "101");
        model.addAttribute("course", "B.Tech CSE");
        model.addAttribute("year", "3rd Year");

        return "dashboard";
    }
}