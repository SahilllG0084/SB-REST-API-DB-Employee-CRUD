package com.cjc.app.service;

import java.util.List;
import com.cjc.app.model.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee employee);

	Employee getEmployee(int id);

	List<Employee> getAllEmployees();

	List<Employee> getEmployees();

	String deleteEmployee(int id);

	Employee updateEmployee(int id, Employee employee);

	Employee editEmployee(int id, Employee emp);

	List<Employee> getEmployeeByPagination(int pageNum, int pageSize);

	List<Employee> getEmployeeBySorting(String direction);

	List<Employee> findEmployeeName(String name);

	List<Employee> getEmployeeByFiltering(String designation, double minSalary, double maxSalary);
}
