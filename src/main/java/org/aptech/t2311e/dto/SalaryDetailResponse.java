package org.aptech.t2311e.dto;

import lombok.Data;

@Data
public class SalaryDetailResponse {
    private EmployeeResponse employee;
    private double allowance;
    private double tax;
    private double insurance;
    private double netSalary;

    public SalaryDetailResponse(EmployeeResponse employee,
                                double baseSalary,
                                double allowance,
                                double tax,
                                double insurance,
                                double netSalary) {
        this.employee = employee;
        this.allowance = allowance;
        this.tax = tax;
        this.insurance = insurance;
        this.netSalary = netSalary;
    }
}
