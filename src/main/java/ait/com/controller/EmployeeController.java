package ait.com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import ait.com.model.Employee;
import ait.com.service.EmployeeService;

@Controller
@RequestMapping("/emp")
public class EmployeeController {
	

    @Autowired
    private EmployeeService empService;

	@GetMapping("/")
	public String showEmployee(Model model) {
		model.addAttribute("emp", new Employee());
		return "emp-index";
	}
	
	@PostMapping("/save")
	public String createEmployee(@ModelAttribute("emp") Employee employee , Model model) {
		String msg = null;
		boolean resp = empService.createEmployee(employee);
		if (resp) {
			msg = "Employee has been Created Successfully !";
		}else {
			msg = "Something went worng !";
		}
		model.addAttribute("msg", msg);
		return "emp-index";
	}
	
	@GetMapping("/all")
	public String getAllEmployees(Model model) {
		
		List<Employee> list = empService.getAllEmployees();
		model.addAttribute("list", list);
		return "data";
	}
	
	
	@GetMapping("/edit/{id}")
	public String editEmployee(@PathVariable Integer id , Model model) {
		
		Employee employee = empService.getEmployeeById(id);
		
		model.addAttribute("emp", employee);
		return "emp-index";
	}
	
	@GetMapping("/delete/{id}")
	public String delteEmployee(@PathVariable Integer id) {
		empService.deleteEmpoyee(id);
		return "redirect:/emp/all";
	}
	
}





