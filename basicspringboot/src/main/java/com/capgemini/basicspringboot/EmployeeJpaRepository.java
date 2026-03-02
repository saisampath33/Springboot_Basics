package com.capgemini.basicspringboot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;

public interface EmployeeJpaRepository extends JpaRepository<Employee,Integer>{
	public Employee getByName(String name);
	//So spring automatically converts this info
	//select * from employees where name = :name (provided as column in entity)
	//
	
	public Employee getBySalary(double salary);
	
	@Modifying
	@Transactional //dml operation runs in a database transaction
	@Query(value="update employee set salary = :newSalary where salary=:oldSalary",nativeQuery = true)
	public int updateBySalary(@Param("oldSalary") double oldSalary,@Param("newSalary") double newSalary);
}
