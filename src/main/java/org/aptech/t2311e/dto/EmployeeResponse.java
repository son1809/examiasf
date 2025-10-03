package org.aptech.t2311e.dto;

import lombok.Data;

@Data
public class EmployeeResponse {
    private Long id;
    private String code;
    private String name;
    private String onboardDate;
    private String status;
    private String position;

    public EmployeeResponse(Long id, String code, String name, String onboardDate, String status, String position) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.onboardDate = onboardDate;
        this.status = status;
        this.position = position;
    }
}
