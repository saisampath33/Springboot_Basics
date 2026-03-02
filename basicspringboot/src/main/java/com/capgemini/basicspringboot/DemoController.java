package com.capgemini.basicspringboot;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//public class DemoController {
//	@GetMapping("/a")
//	@ResponseBody                       //send only the data not html page(Just share the data)
//	public String getHi() {
//		return "Hi";
//	}
//}


@RestController    //combination of controller and response body
public class DemoController {
	@Autowired
	EmployeeJpaRepository jpa;
	@GetMapping("/a")
	
	public String getHi() {
		return "Hi";
	}
	
//	@GetMapping("/b")
	//http://localhost:8080/b?name=sai
//	public String sendData(@RequestParam String name) {
//		System.out.println(name);
//		return "Success";
//	}
	
	@GetMapping("/b/{name}/{id}")
	//http://localhost:8080/b/sai/33
	public String sendData(@PathVariable String name,@PathVariable String id) {
		System.out.println(name);
		System.out.println(id);
		return "Success";
	}
	
	@PostMapping("/emp")
	public String createEmployee(@RequestBody Employee e) {
		jpa.save(e);
		return "Successfully Added!";
	}
	//spring web -> jackson jar file -> java to json  or json to java
	//http://localhost:9091/reqParam?name=Varun&id=12217815
		@GetMapping("/reqParam")
		public String getData(@RequestParam String name, @RequestParam int id) {
			System.out.println(name);
			System.out.println(id);
			return "Received RequestParam -> Name: " + name + ", Id: " + id;
		}
	
	@GetMapping("get-id/{id}")
	public Employee getById(@PathVariable int id) { 
		Optional<Employee> emp = jpa.findById(id);
		if(emp.isPresent()) {
			return emp.get();
		}
		return null;
	}
	
	@GetMapping("/get-all")
	public List<Employee> getAllEmployee() {
		List<Employee> res = jpa.findAll();
		return res;
	}
	
	@PutMapping("/updateId/{id}")
	public String updateEmployee(@PathVariable int id,@RequestBody Employee employee) {
		Employee emp=getById(id);
		emp.setId(employee.getId());
		emp.setName(employee.getName());
		emp.setSalary(employee.getSalary());
		
		jpa.save(emp);
		return "Data Updated";
		
	}
	
	@PatchMapping("/partialUpdate/{id}")
	public String updatePartialEmployee(@PathVariable int id,@RequestBody Employee emp) {
		Employee employee=getById(id);
		
		if(emp==null) {
			throw new EmployeeNotFoundException("Employee not found with id: "+id);
		}
		if(emp.getName()!=null) {
			employee.setName(emp.getName());
		}else if(emp.getId()!=0) {
			employee.setId(emp.getId());
		}else if(emp.getSalary()!=0.0){
			employee.setSalary(emp.getSalary());
			
		}
		jpa.save(employee);
		
		 return "Updated the Partial data of the employee";
	}

	
	@DeleteMapping("/deleteEmp/{id}")
	public String deleteEmployee(@PathVariable int id) {
		Employee employee=getById(id);
		if(employee==null) {
			throw new EmployeeNotFoundException("Employee not found with id: "+id);
		}
		jpa.delete(employee);
		
		return "Employee Deleted Successfully";
	}
	
	@GetMapping("/getByName/{name}")
	public Employee findByName(@PathVariable String name) {
		return jpa.getByName(name);
	}
	
	@GetMapping("/getBySalary/{salary}")
	public Employee findBySalary(@PathVariable double salary) {
		return jpa.getBySalary(salary);
	}
	
	@PatchMapping("updateBySalary/{oldSalary}/{newSalary}")
	public String updateEmpBySalary(@PathVariable double oldSalary,@PathVariable double newSalary) {
		int cnt = jpa.updateBySalary(oldSalary, newSalary);
		if(cnt>0) {
			return "Updated";
		}else {
			throw new EmployeeNotFoundException("Employee not found with salary : "+oldSalary);
		}
	}
	
	//Just prints the message that passes in exception not whole error
	//localexception
//	@ExceptionHandler(EmployeeNotFoundException.class)
//	public String handleException(EmployeeNotFoundException ex) {
//		return ex.getMessage();
//	}
	
	@GetMapping("/get-page/{page}/{size}")
	public List<Employee> getEmpData(@PathVariable int page,@PathVariable int size) {
		Page<Employee> pageable = jpa.findAll(PageRequest.of(page, size));
		return pageable.getContent();
	}
	
}
