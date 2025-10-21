package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public interface EmployeeService {
		
	void addEmployee(Employee Emp);
	List<Employee> getAllEmployees();
	Employee getEmployeeById(int id) throws EmployeeNotFoundException;
	void updateEmployee(Employee employee) throws EmployeeNotFoundException;
	void deleteEmployeeById(int id)throws EmployeeNotFoundException;
}
