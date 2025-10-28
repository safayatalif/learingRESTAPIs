package com.alif.learingRESTAPIs.controller;

import com.alif.learingRESTAPIs.dto.StudentDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/student")
    public StudentDto getStudent() {
        return new StudentDto(12121, "name1" , "abc@gmail.com");
    }
}
