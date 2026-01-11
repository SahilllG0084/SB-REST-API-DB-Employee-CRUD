package com.cjc.app.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.cjc.app.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
       
	   List<Employee>findByName(String name);
	   
	   @Query(
			"SELECT e FROM Employee e " +
	        "WHERE (:designation IS NULL OR e.designation = :designation) " +
		    "AND (:minSalary IS NULL OR e.salary >= :minSalary) " +
	        "AND (:maxSalary IS NULL OR e.salary <= :maxSalary) "
	   )
	   List<Employee> filterEmployees(
		  @Param("designation") String designation,
		  @Param("minSalary") Double minSalary,
		  @Param("maxSalary") Double maxSalary
	   );
}
