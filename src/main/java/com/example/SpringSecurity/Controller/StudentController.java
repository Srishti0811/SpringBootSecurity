package com.example.SpringSecurity.Controller;

import com.example.SpringSecurity.Model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

@RestController
public class StudentController {
    private List<Student> arr = new ArrayList<>(List.of(new Student(1, "Srishti",98),
            new Student(2, "SD",95),
            new Student(3, "SFE",93)));

    @GetMapping("/students")
    public List<Student> getStudents(){
        return arr;
    }

    //If we want to perform post, put or delete requests with spring security
    //we need to send csrf token in the header each time from postman
    //we can disable this by using custom filter - http.build();
    //We dont hv to go through default filter chain provided by spring security
    //SecurityFilterChain: The central concept. It's a chain of Filter objects, each responsible for a specific aspect of security (authentication, authorization, etc.). The order of these filters is crucial.
    //Component-based Configuration: A more modern approach using @Configuration and @Bean to define security configuration components.
    @GetMapping("/getcsrf")
    public CsrfToken getStudents(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student){
        arr.add(student);
        return student;
    }
}
