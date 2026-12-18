package in.sp.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.sp.main.entity.Employee;
import in.sp.main.repository.EmployeeRepository;

@Service
public class EmployeeService 
{
	private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) 
    {
        this.repository = repository;
    }

    // Create employee
    public Employee addEmployee(Employee employee) 
    {
        return repository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() 
    {
        return repository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) 
    {
        return repository.findById(id).orElse(null);
    }

    // Update employee
    public Employee updateEmployee(Long id, Employee employee) 
    {
    	Employee existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(employee.getName());
            existing.setEmail(employee.getEmail());
            existing.setDepartment(employee.getDepartment());
            existing.setSalary(employee.getSalary());

            return repository.save(existing);
        }

        return null;
    }

    // Delete employee
    public void deleteEmployee(Long id) 
    {
        repository.deleteById(id);
    }
}
