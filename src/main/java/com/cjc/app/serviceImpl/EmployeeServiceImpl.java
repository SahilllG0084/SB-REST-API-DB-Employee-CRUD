package com.cjc.app.serviceImpl;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.cjc.app.exception.EmployeeNotFoundException;
import com.cjc.app.model.Employee;
import com.cjc.app.repository.EmployeeRepository;
import com.cjc.app.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    
	@Autowired
	private EmployeeRepository emprepo;

	@Override
	public Employee saveEmployee(Employee employee) {
		
		Employee save = emprepo.save(employee);
		
		return save;
	}

	@Override
	public Employee getEmployee(int id) {
		
		if(emprepo.existsById(id))
		{
			Employee employee = emprepo.findById(id).get();
			
			return employee;
		}
		
		throw new EmployeeNotFoundException("Employee Not Found For Given Id : " + id);
	}

	@Override
	public List<Employee> getAllEmployees() {	
		
		return emprepo.findAll();
	}

	@Override
	public List<Employee> getEmployees() {
		
		List<Employee> list = emprepo.findAll();
		
		return list;
	}

	@Override
	public String deleteEmployee(int id) {
		
		String msg = "";
		
		if(emprepo.existsById(id))
		{
			emprepo.deleteById(id);
			
			msg = "Employee Record Deleted Successfully For Given Employee Id :"+id;
			
			return msg;
		}
		  msg = "Employee Is Not Found For A Given Id :"+id;
		  
		  return msg;
	   }

	@Override
	public Employee updateEmployee(int id, Employee employee) {
		
		if(emprepo.existsById(id))
		{
			Employee dbemp = emprepo.findById(id).get();
			
			dbemp.setName(employee.getName());
			dbemp.setDesignation(employee.getDesignation());
			dbemp.setSalary(employee.getSalary());
			Employee savedemp = emprepo.save(dbemp);
			
			return savedemp;	
		}
		return null;
	}

	@Override
	public Employee editEmployee(int id, Employee emp) {
		
		if(emprepo.existsById(id))
		{
			 Employee dbemp = emprepo.findById(id).get();
			 
			 if(emp.getName() != null)
			 {
				 dbemp.setName(emp.getName());
			 }
			 
			 if(emp.getDesignation() != null)
			 {
				 dbemp.setDesignation(emp.getDesignation());
			 }
			 
			 if(emp.getSalary() != null)
			 {
				 dbemp.setSalary(emp.getSalary());
			 }
			 
			 Employee saveEmp = emprepo.save(dbemp);
			 
			 return saveEmp;
		}
		
		return null;
	} 
	
	@Override
	public List<Employee> getEmployeeByPagination(int pageNum, int pageSize) {
		
		Pageable pages = PageRequest.of(pageNum, pageSize);
		
		Page<Employee> findedemps = emprepo.findAll(pages);
		
		if(findedemps.hasContent())
		{
		       return findedemps.getContent();
		}		
      		   return null;
	}
	
	@Override
	public List<Employee> getEmployeeBySorting(String direction) {
		
		Sort sort;
		
		if(direction != null && direction.equalsIgnoreCase("desc"))
		{
			sort = Sort.by(Sort.Direction.DESC, "salary");
		}
		else
		{
			sort = Sort.by(Sort.Direction.ASC, "salary");
		}
		
		return emprepo.findAll(sort);
	}
	
	@Override
	public List<Employee> findEmployeeName(String name) {
		
		List<Employee> emplist = emprepo.findByName(name);
		
		if(!emplist.isEmpty())
		   return emplist;
		else
		   return Collections.emptyList();
	}
	
	@Override
	public List<Employee> getEmployeeByFiltering(String designation, double minSalary, double maxSalary) {
		
		return emprepo.filterEmployees(designation, minSalary, maxSalary);
	}
}
