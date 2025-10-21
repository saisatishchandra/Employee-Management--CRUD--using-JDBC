package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	EmployeeDao ed=new EmployeeDaoImpl();

	@Override
	public void addEmployee(Employee Emp) {
		ed.save(Emp);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return ed.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		
		return ed.findById(id);
	}

	@Override
	public void updateEmployee(Employee employee) throws EmployeeNotFoundException {
		ed.update(employee);
		
	}

	@Override
	public void deleteEmployeeById(int id) throws EmployeeNotFoundException {
		ed.deleteById(id);
		
	}

}
