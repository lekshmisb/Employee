package MachineTest.example.MT.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import MachineTest.example.MT.Entity.Employee;
import MachineTest.example.MT.Service.EmployeeService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
@Validated
public class EmployeeController 
{
	 @Autowired
	    private EmployeeService service;

	    //Get all employees
	    @GetMapping
	    public List<Employee> getAllEmployees() {
	        return service.getAllEmployees();
	    }

	    //get employee by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
	        Optional<Employee> emp = service.getEmployeeById(id);
	        return emp.map(ResponseEntity::ok)
	                  .orElse(ResponseEntity.notFound().build());
	    }

	    // Adds new employee
	    @PostMapping
	    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee) {
	        return ResponseEntity.ok(service.saveEmployee(employee));
	    }

	    // Update existing employee
	    @PutMapping("/{id}")
	    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,
	                                                   @Valid @RequestBody Employee employee) {
	        Employee updated = service.updateEmployee(id, employee);
	        if (updated != null)
	            return ResponseEntity.ok(updated);
	        else
	            return ResponseEntity.notFound().build();
	    }

	    //Deleted employee by id
	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
	        service.deleteEmployee(id);
	        return ResponseEntity.ok("Employee deleted successfully");
	    }

}
