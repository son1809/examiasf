package org.aptech.t2311e.controller;

import org.aptech.t2311e.dto.EmployeeRequest;
import org.aptech.t2311e.dto.EmployeeResponse;
import org.aptech.t2311e.dto.SalaryDetailResponse;
import org.aptech.t2311e.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public EmployeeResponse addEmployee(@RequestBody EmployeeRequest request) {
        return employeeService.addEmployee(request);
    }

    @GetMapping
    public List<EmployeeResponse> getEmployees(
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String onboardDate,
            @RequestParam(required = false) String code
    ) {
        return employeeService.getEmployees(position, onboardDate, code);
    }

    @GetMapping("/{id}")
    public SalaryDetailResponse getEmployeeDetail(@PathVariable Long id) {
        return employeeService.getEmployeeDetail(id);
    }

    @GetMapping("/statistics/cost")
    public double getTotalCost() {
        return employeeService.getTotalCost();
    }
}
