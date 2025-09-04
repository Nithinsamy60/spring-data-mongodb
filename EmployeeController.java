package repository.controller;

public class EmployeeController {
    
}
package com.example.employee.controller;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    // Landing page form
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("employee", new Employee());
        return "index";
    }

    // Save employee
    @PostMapping("/addEmployee")
    public String addEmployee(@ModelAttribute Employee employee) {
        repository.save(employee);
        return "redirect:/displayAll";
    }

    // Show all employees
    @GetMapping("/displayAll")
    @ResponseBody
    public List<Employee> displayAll() {
        return repository.findAll();
    }

    // Show employee by ID
    @GetMapping("/display/{employeeId}")
    @ResponseBody
    public Employee displayById(@PathVariable String employeeId) {
        return repository.findByEmployeeId(employeeId);
    }
}
