package com.wedn8.jpaProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(JpaProjectApplication.class, args);
	}

}



//Basic retrieval
//
//List<Employee> findByFirstName(String firstName);
//
//List<Employee> findByLastName(String lastName);
//
//Employee findByEmail(String email);
//
//List<Employee> findByDepartment(String department);
//
//AND / OR conditions
//
//List<Employee> findByFirstNameAndLastName(
//	    String firstName, String lastName);
//
//	List<Employee> findByDepartmentAndAge(
//	    String department, int age);
//
//	List<Employee> findByFirstNameOrEmail(
//	    String firstName, String email);
//
//	List<Employee> findByAgeAndSalaryGreaterThan(
//	    int age, double salary);
//	
//
//	Comparison operators
//	
//	
//	
//	List<Employee> findByAgeGreaterThan(int age);
//
//	List<Employee> findBySalaryLessThan(double salary);
//
//	List<Employee> findByAgeGreaterThanEqual(int age);
//
//	List<Employee> findBySalaryBetween(
//	    double min, double max);
//	
//	
//	Sorting and Top records
//	
//	
//	List<Employee> findAllByOrderBySalaryDesc();
//
//	List<Employee> findByDepartmentOrderBySalaryDesc(
//	    String department);
//
//	List<Employee> findTop3ByOrderBySalaryDesc();
//
//	List<Employee> findFirstByOrderByJoiningDateAsc();
//	
//	
//	Like and Contains
//	
//	List<Employee> findByFirstNameContaining(String name);
//
//	List<Employee> findByFirstNameStartingWith(String prefix);
//
//	List<Employee> findByLastNameContainingIgnoreCase(
//	    String lastName);
//	
//	IN and Null conditions
//	
//	
//	List<Employee> findByDepartmentIn(
//		    List<String> departments);
//
//		List<Employee> findByAgeNotIn(List<Integer> ages);
//
//		List<Employee> findByEmailIsNull();
//
//		List<Employee> findByJoiningDateIsNotNull();
//		
//		
//		Count, Exists and Delete
//		
//		
//		long countByDepartment(String department);
//
//		long countByAgeGreaterThan(int age);
//
//		boolean existsByEmail(String email);
//
//		void deleteByAgeLessThan(int age);
//		
//		
//		
//		
//		
//		Date-based queries
//		
//		
//		List<Employee> findByJoiningDateAfter(LocalDate date);
//
//		List<Employee> findByJoiningDateBefore(LocalDate date);
//
//		List<Employee> findByJoiningDateBetween(
//		    LocalDate startDate, LocalDate endDate);
//	
//	
//	DATe 
//	
//	 private LocalDate joiningDate;
//	
//	
//	import java.time.LocalDate;  -- in entity class 
//	
//	
//	// Employees who joined after a date
//	List<Employee> findByJoiningDateAfter(LocalDate date);
//
//	// Employees who joined before a date
//	List<Employee> findByJoiningDateBefore(LocalDate date);
//
//	// Employees who joined on a particular date
//	List<Employee> findByJoiningDate(LocalDate date);
//
//	// Employees between two dates
//	List<Employee> findByJoiningDateBetween(
//	    LocalDate start, LocalDate end);
//
//	// Employees who joined on or after a date
//	List<Employee> findByJoiningDateGreaterThanEqual(LocalDate date);
//
//	// Employees who joined on or before a date
//	List<Employee> findByJoiningDateLessThanEqual(LocalDate date);
//
//	// Latest joining employees first
//	List<Employee> findAllByOrderByJoiningDateDesc();
//
//	// Earliest joining employee
//	Employee findFirstByOrderByJoiningDateAsc();
//	
//	
//	
//	@Service
//	@RequiredArgsConstructor
//	public class EmployeeService {
//
//	    private final EmployeeRepository repo;
//
//	    public List<Employee> getEmployeesAfterDate() {
//
//	        LocalDate date = LocalDate.of(2024, 1, 1);
//
//	        return repo.findByJoiningDateAfter(date);
//	    }
//
//	    public List<Employee> getEmployeesBetweenDates() {
//
//	        LocalDate start = LocalDate.of(2023, 1, 1);
//	        LocalDate end = LocalDate.of(2024, 12, 31);
//
//	        return repo.findByJoiningDateBetween(start, end);
//	    }
//	}