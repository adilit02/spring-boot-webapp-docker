package ait.com.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import ait.com.model.Employee;
import ait.com.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	private static List<Employee> empList =new ArrayList<>();
	
	static {
		empList.add(new Employee(101, "Smit", "98374938745", 50000.0, "Dev", "user"));
		empList.add(new Employee(102, "Adam", "98374938745", 50000.0, "Dev", "user"));
		empList.add(new Employee(103, "Rani", "98374938745", 50000.0, "Dev", "user"));
		empList.add(new Employee(104, "Raju", "98374938745", 50000.0, "Dev", "user"));
		empList.add(new Employee(105, "Kamal", "98374938745", 50000.0, "Dev", "user"));
		empList.add(new Employee(106, "Jhon", "98374938745", 50000.0, "Dev", "user"));
		
	}

	@Override
	public boolean createEmployee(Employee emp) {
		boolean flag = false;
		
		empList.add(emp);
		
		int id = emp.getId();
		
		if (id>0) {
			flag = true;
		}else {
			flag = false;
		}
		
		return flag;
	}

	@Override
	public List<Employee> getAllEmployees() {		
		return empList;
	}

	@Override
	public Employee getEmployeeById(Integer id) {
		for(Employee e : empList ) {
			if(e.getId() == id) {
				return e;
			}
		}
		return null;
	}

	@Override
	public void updateEmployee(Employee employee) {
		
		for(Employee e: empList) {
			if (e.getId() == employee.getId()) {			
				e.setName(employee.getName());
				e.setMobile(employee.getMobile());
				e.setDept(employee.getDept());
				e.setSalary(employee.getSalary());
				e.setRoles(employee.getRoles());
			}
		}
		
	}

	@Override
	public void deleteEmpoyee(Integer id) {
		empList.removeIf(emp -> emp.getId()==id);
		
	}

}
