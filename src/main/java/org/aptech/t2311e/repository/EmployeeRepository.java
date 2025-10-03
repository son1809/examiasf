package org.aptech.t2311e.repository;

import org.aptech.t2311e.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByPositionContainingIgnoreCase(String position);
    List<Employee> findByOnboardDateContaining(String onboardDate);
    List<Employee> findByCodeContainingIgnoreCase(String code);
}
