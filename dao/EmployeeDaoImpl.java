package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.util.DBConnectionUtil;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public void save(Employee employee) {
		String sql="insert into Employees(id,name,department,salary)values(?,?,?,?)";
		
		try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setInt(1,employee.getId());
			ps.setString(2,employee.getName());
			ps.setString(3,employee.getDepartment());
			ps.setDouble(4,employee.getSalary());
			
			ps.executeUpdate();
			System.out.println("Employee saved :"+employee);
			
		} catch (SQLException e) {
			
			System.out.println("save failed :"+e.getMessage());
		}
		
		
	}

	@Override
	public List<Employee> findAll() {
			String sql="select *from employees";
			List<Employee>emp=new ArrayList<>();
		try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
			
		
			ResultSet rs= ps.executeQuery();
			
			while(rs.next()) {
				emp.add(new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)));
				
			}
		} catch (SQLException e) {
			
			System.out.println("save failed :"+e.getMessage());
		
		}
		return emp;
	}

	@Override
	public Employee findById(int id) throws EmployeeNotFoundException {
		String sql="select *from employees where id=?";
		Employee em=null;
		try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
		
		ps.setInt(1,id);
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
		 em=new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
	}
		else {
			throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
		}
		}
		catch(SQLException e) {
			System.out.println("save failed :"+e.getMessage());
		}
	return  em;
		
	}

	@Override
	public void update(Employee employee) throws EmployeeNotFoundException {
		
		String sql="update Employees set name=?,department=?,salary=? where id=?";
		boolean notfound=true;
		List<Employee>list=findAll();
		for(Employee em:list) {
			if(em.getId()==employee.getId()) {
				notfound=false;
				try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
					
					
					ps.setString(1,employee.getName());
					ps.setString(2,employee.getDepartment());
					ps.setDouble(3,employee.getSalary());
					ps.setInt(4,employee.getId());
					ps.executeUpdate();
					System.out.println("Employee updated :"+employee);
					break;
					
				} catch (SQLException e) {
					
					System.out.println("save failed :"+e.getMessage());
				}
				
			}
			
				
		}
			if(notfound) {
				throw new EmployeeNotFoundException("Employee with ID " + employee.getId() + " not found.");
			}
		
		
		
	}

	@Override
	public void deleteById(int id) throws EmployeeNotFoundException {
			
			String sql="delete from Employees where id=?";
		
		List<Employee>list=findAll();
		boolean notfound=true;
		for(Employee em:list) {
			System.out.println(em.getId());
			if(em.getId()==id) {
				try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
					
					
					
					ps.setInt(1,id);
					ps.executeUpdate();
					System.out.println("Employee Deleted :"+em);
					list.remove(em);
					notfound=false;
					break;
					
				} catch (SQLException e) {
					
					System.out.println("save failed :"+e.getMessage());
				}
				
			}
				
		}
		if(notfound) {
			throw new EmployeeNotFoundException("Employee with ID " +id + " not found.");
		}
		
	}

}
