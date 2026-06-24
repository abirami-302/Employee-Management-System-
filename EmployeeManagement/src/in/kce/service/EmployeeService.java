package in.kce.service;

import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
	EmployeeDAO empdao = new EmployeeDAO();

	// Save Employee
	public boolean saveEmployee(int empId, String empName, String desig) {
		Employee emp = new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		return empdao.saveEmployee(emp);
	}

	// Update Employee
	public boolean updateEmployee(int empId, String empName, String designation) {
		Employee emp = new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(designation);
		return empdao.updateEmployee(emp);
	}

	// Delete Employee
	public boolean deleteEmployee(int empId) {
		return empdao.deleteEmployee(empId);
	}

	// Fetch one Employee
	public Employee getEmployee(int empId) {
		return empdao.getEmployee(empId);
	}

	// Fetch all Employees
	public ArrayList<Employee> getAllEmployees() {
		return empdao.getAllEmployees();
	}
}