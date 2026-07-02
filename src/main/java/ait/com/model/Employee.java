package ait.com.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	private Integer id;
	private String name;
	private String mobile;
	private Double salary;
	private String dept;
	private String roles;
}
