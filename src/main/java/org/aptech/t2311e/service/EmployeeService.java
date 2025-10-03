package org.aptech.t2311e.service;

import org.aptech.t2311e.dto.EmployeeRequest;
import org.aptech.t2311e.dto.EmployeeResponse;
import org.aptech.t2311e.dto.SalaryDetailResponse;
import org.aptech.t2311e.entity.Employee;
import org.aptech.t2311e.entity.Salary;
import org.aptech.t2311e.repository.EmployeeRepository;
import org.aptech.t2311e.util.SalaryCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeResponse addEmployee(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setCode(request.getCode());
        employee.setName(request.getName());
        employee.setOnboardDate(request.getOnboardDate());
        employee.setStatus(request.getStatus());
        employee.setPosition(request.getPosition());

        Salary salary = new Salary();
        salary.setBaseSalary(request.getBaseSalary());
        salary.setAllowance(request.getAllowance());

        double tax = SalaryCalculator.calculateTax(request.getBaseSalary());
        double insurance = SalaryCalculator.INSURANCE;
        double net = SalaryCalculator.calculateNetSalary(
                request.getBaseSalary(), request.getAllowance(), tax, insurance
        );

        salary.setTax(tax);
        salary.setInsurance(insurance);
        salary.setNetSalary(net);
        salary.setEmployee(employee);

        employee.setSalary(salary);

        Employee saved = employeeRepository.save(employee);

        return new EmployeeResponse(
                saved.getId(), saved.getCode(), saved.getName(),
                saved.getOnboardDate(), saved.getStatus(), saved.getPosition()
        );
    }

    public List<EmployeeResponse> getEmployees(String position, String onboardDate, String code) {
        List<Employee> employees;

        if (position != null) {
            employees = employeeRepository.findByPositionContainingIgnoreCase(position);
        } else if (onboardDate != null) {
            employees = employeeRepository.findByOnboardDateContaining(onboardDate);
        } else if (code != null) {
            employees = employeeRepository.findByCodeContainingIgnoreCase(code);
        } else {
            employees = employeeRepository.findAll();
        }

        List<EmployeeResponse> result = new ArrayList<>();
        for (Employee e : employees) {
            if ("đang làm việc".equalsIgnoreCase(e.getStatus())) {
                result.add(new EmployeeResponse(
                        e.getId(), e.getCode(), e.getName(),
                        e.getOnboardDate(), e.getStatus(), e.getPosition()
                ));
            }
        }
        return result;
    }

    public SalaryDetailResponse getEmployeeDetail(Long id) {
        Employee e = employeeRepository.findById(id).orElseThrow();
        Salary s = e.getSalary();
        return new SalaryDetailResponse(
                new EmployeeResponse(e.getId(), e.getCode(), e.getName(),
                        e.getOnboardDate(), e.getStatus(), e.getPosition()),
                s.getBaseSalary(), s.getAllowance(), s.getTax(),
                s.getInsurance(), s.getNetSalary()
        );
    }

    public double getTotalCost() {
        List<Employee> employees = employeeRepository.findAll();
        double total = 0;
        for (Employee e : employees) {
            if ("đang làm việc".equalsIgnoreCase(e.getStatus())) {
                Salary s = e.getSalary();
                total += s.getNetSalary() + (2 * s.getInsurance()) + s.getAllowance();
            }
        }
        return total;
    }
}
