package ait.com.service;

import java.util.List;

import ait.com.model.Employee;

public interface EmployeeService {

	public boolean createEmployee(Employee emp);
	
	public List<Employee> getAllEmployees();
	
	public Employee getEmployeeById(Integer id);
	
	public void updateEmployee(Employee employee);
	
	public void deleteEmpoyee(Integer id);
}
