package com.cjc.app.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.app.model.Employee;
import com.cjc.app.model.Employees;
import com.cjc.app.service.EmployeeService;

@RestController
@RequestMapping(value = "/api")
public class EmployeeController {
     
	 @Autowired
	 private EmployeeService empserv;
	 
	 @PostMapping(value = "/addEmployee", produces = {"application/xml", "application/json"}, consumes = {"application/xml", "application/json"})
	 public Employee addEmployee(@RequestBody Employee employee)
	 {
		Employee dbemp = empserv.saveEmployee(employee);
		
		return dbemp;
	 }
	 
	 @GetMapping(value = "/getEmployee/{id}" , produces = {"application/xml" , "application/json"})
	 public Employee getEmployee(@PathVariable("id") int id)
	 {
		 System.out.println("Employee Data Fetched : "+id);
		 
		 Employee emp = empserv.getEmployee(id);
		
		return emp;
	 }
	 
	 @GetMapping(value = "/getEmployees")
	 public List<Employee> getAllEmployees()
	 {
		 List<Employee> list = empserv.getAllEmployees();
		 
		 return list;
	 }
	 
	 @GetMapping(value = "/getEmployees-xml" , consumes = {"application/xml"} , produces = {"application/xml"})
	 public Employees getAllEomployeesXml()
	 {   
		 List<Employee> list = empserv.getEmployees();
		 
		 Employees emp = new Employees();
		 emp.setEmplist(list);
		 
		 return emp;
	 }
	 
	 @DeleteMapping(value = "/deleteEmployee/{id}")
	 public String deleteEmployee(@PathVariable ("id") int id)
	 {
		 String msg = empserv.deleteEmployee(id);
		 
		 return msg;
	 }
	 
	 @PutMapping(value = "/updateEmployee/{id}") 
	 public Employee updateEmployee(@PathVariable("id") int id, @RequestBody Employee employee)
	 {
		   Employee updateEmployee = empserv.updateEmployee(id, employee);
		   
		   return updateEmployee;
	 }
	 
	 @PatchMapping(value = "/editEmployee/{id}")
	 public Employee editEmplopyee(@PathVariable("id") int id, @RequestBody Employee emp)
	 {
		    Employee editEmployee = empserv.editEmployee(id, emp);
		    
		    return editEmployee;
	 }
}
