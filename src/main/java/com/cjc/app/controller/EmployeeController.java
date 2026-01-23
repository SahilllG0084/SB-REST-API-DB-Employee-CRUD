package com.cjc.app.controller;

import java.time.LocalDateTime;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.cjc.app.exception.ApiError;
import com.cjc.app.exception.EmployeeNotFoundException;
import com.cjc.app.model.Employee;
import com.cjc.app.model.Employees;
import com.cjc.app.service.EmployeeService;

@RestController
@RequestMapping(value = "/api/v2")
public class EmployeeController {
     
	 private EmployeeService empserv;
	 
	 public EmployeeController(EmployeeService empserv) {
		super();
		this.empserv = empserv;
	}

	 @PostMapping(value = "/employees",produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}, 
			                           consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee)
	 {
		Employee dbemp = empserv.saveEmployee(employee);
		
		if(dbemp != null)
		{
			return new ResponseEntity<Employee>(dbemp, HttpStatus.CREATED);
		}
		    return new ResponseEntity<Employee>(HttpStatus.INTERNAL_SERVER_ERROR);
	 }
	 
	 @GetMapping(value = "/employees/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public ResponseEntity<Employee> getEmployee(@PathVariable("id") int id)
	 {
		 System.out.println("Employee Data Fetched : "+id);
		 
		 Employee emp = empserv.getEmployee(id);
		
		 if(emp != null)
		 {
			 return new ResponseEntity<Employee>(emp, HttpStatus.OK);
		 }
		     return new ResponseEntity<Employee>(HttpStatus.NOT_FOUND);
	 }
	 
	 @GetMapping(value = "/employees", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public ResponseEntity<List<Employee>> getAllEmployees()
	 {
		 List<Employee> list = empserv.getAllEmployees();
		 
		 if(!list.isEmpty())
		 {
			 return new ResponseEntity<List<Employee>>(list, HttpStatus.FOUND);
		 }
		     return new ResponseEntity<List<Employee>>(HttpStatus.NO_CONTENT);
	 }
	 
	 @GetMapping(value = "/employees-xml", produces = {MediaType.APPLICATION_XML_VALUE})
	 public Employees getAllEomployeesXml()
	 {   
		 List<Employee> list = empserv.getEmployees();
		 
		 Employees emp = new Employees();
		 emp.setEmplist(list);
		 
		 return emp;
	 }
	 
	 @DeleteMapping(value = "/employees/{id}")
	 public String deleteEmployee(@PathVariable ("id") int id)
	 {
		 String msg = empserv.deleteEmployee(id);
		 
		 return msg;
	 }
	 
	 @PutMapping(value = "/employees/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}, 
			                                consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}) 
	 public Employee updateEmployee(@PathVariable("id") int id, @RequestBody Employee employee)
	 {
		   Employee updateEmployee = empserv.updateEmployee(id, employee);
		   
		   return updateEmployee;
	 }
	 
	 @PatchMapping(value = "/employees/{id}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}, 
			                                  consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public Employee editEmplopyee(@PathVariable("id") int id, @RequestBody Employee emp)
	 {
		    Employee editEmployee = empserv.editEmployee(id, emp);
		    
		    return editEmployee;
	 }
	 
	 @GetMapping(value = "/employees/paging", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public List<Employee> getEmployeeByPagination(@RequestParam(defaultValue = "0")int pageNum, 
			                                       @RequestParam(defaultValue = "10") int pageSize)
	 {
		   return empserv.getEmployeeByPagination(pageNum , pageSize); 
	 }
	 
	 @GetMapping(value = "/employees/sortBySalary", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public List<Employee> getEmployeeBySorting(@RequestParam(defaultValue = "asc") String direction)
	 {
		 return empserv.getEmployeeBySorting(direction);
	 }
	 
	 @GetMapping(value = "/employees/findByName/{name}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public List<Employee> getEmployeeByName(@PathVariable("name") String name)
	 {
		 return empserv.findEmployeeName(name);
	 }
	 
	 @GetMapping(value = "/employees/filter", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
	 public List<Employee> getEmployeeByFiltering(@RequestParam(required = false) String designation,
			                                      @RequestParam(required = false) double minSalary,
			                                      @RequestParam(required = false) double maxSalary)
	 {
		 return empserv.getEmployeeByFiltering(designation, minSalary, maxSalary);
	 }
	 
	 @ExceptionHandler(value = EmployeeNotFoundException.class)
	 public ResponseEntity<ApiError> handleEmployeeNotFoundException(EmployeeNotFoundException e, HttpServletRequest request)
	 {
		 ApiError apiError = new ApiError();
		 
		 apiError.setTimestamp(LocalDateTime.now());
		 apiError.setStatus(HttpStatus.NOT_FOUND.value());
		 apiError.setPath(request.getRequestURI());
		 apiError.setMessage(e.getMessage());
		 
		 return new ResponseEntity<ApiError>(apiError, HttpStatus.NOT_FOUND);
	 }
}
