package org.aptech.t2311e.dto;

public class EmployeeRequest {
    private String code;
    private String name;
    private String onboardDate;
    private String status;
    private String position;
    private double baseSalary;
    private double allowance;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOnboardDate() { return onboardDate; }
    public void setOnboardDate(String onboardDate) { this.onboardDate = onboardDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public double getAllowance() { return allowance; }
    public void setAllowance(double allowance) { this.allowance = allowance; }
}
