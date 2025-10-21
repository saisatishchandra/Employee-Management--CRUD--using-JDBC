package com.codegnan.controller;

import java.util.List;
import java.util.Scanner;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.service.EmployeeService;
import com.codegnan.service.EmployeeServiceImpl;

public class EmployeeController {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n;
		EmployeeService es=new EmployeeServiceImpl();
		do {
		System.out.println("1. Add Employee");
		System.out.println("2. Get All Employees");
		System.out.println("3. Find Employee By Id");
		System.out.println("4. Update Employee");
		System.out.println("5. Delete Employee By Id");
		System.out.println("6.Exit");
		System.out.println("Enter Your Choice :");
		 n=sc.nextInt();
		 if(n==6) {
			 System.out.println("Exited");
			 break;
		 }
		 
		 switch(n) {
		 case 1:
			 System.out.println("Enter Employee Id :");
			 int id=sc.nextInt();
			 sc.nextLine();
			 System.out.println("Enter Employee Name :");
			 String name=sc.nextLine();
			 System.out.println("Enter Employee Department :");
			 String dpt=sc.nextLine();
			 System.out.println("Enter Employee Salary :");
			 double sal=sc.nextDouble();
			 Employee emp=new Employee(id,name,dpt,sal);
			 es.addEmployee(emp);
			 break;
		
		 case 2:
			 List<Employee>empList=es.getAllEmployees();
			 for(Employee e:empList) {
				 System.out.println(e);
			 }
			 if(empList.size()==0) {
				 System.out.println("No Employees In Data Base.");
			 }
			 break;
			 
		 case 3:
			 System.out.println("Enter the id of The Employee to Find :");
			 int fid=sc.nextInt();
			 try {
				System.out.println(es.getEmployeeById(fid));
			} catch (EmployeeNotFoundException e1) {
				
				e1.printStackTrace();
			}
			break;
		 case 4:
			 System.out.println("Enter Employee Id :");
			 int uid=sc.nextInt();
			 sc.nextLine();
			 System.out.println("Enter Employee Name :");
			 String uname=sc.nextLine();
			 System.out.println("Enter Employee Department :");
			 String udpt=sc.nextLine();
			 System.out.println("Enter Employee Salary :");
			 double usal=sc.nextDouble();
			 Employee uemp=new Employee(uid,uname,udpt,usal);
			 try {
				es.updateEmployee(uemp);
			} catch (EmployeeNotFoundException e1) {
				
				e1.printStackTrace();
			}
			break;
			 
		 case 5:
			 System.out.println("Enter Employee Id To delete :");
			 int did=sc.nextInt();
			 try {
				es.deleteEmployeeById(did);
			} catch (EmployeeNotFoundException e1) {
				
				e1.printStackTrace();
			}
			 
		 
		default:
			System.out.println("Enter Correct choice.");
			 
		 }
	}while(n!=6);
		
	sc.close();
	}

}
