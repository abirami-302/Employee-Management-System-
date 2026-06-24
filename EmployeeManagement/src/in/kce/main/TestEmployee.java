package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;
import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

	public static void main(String[] args) {
		while(true) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Employee Management ");
		System.out.println("1.Store Employee");
		System.out.println("2.Update Employee");
		System.out.println("3.Fetch One Employee");
		System.out.println("4.Fetch All Employees");
		System.out.println("5.Delete Employee");
		System.out.println("6.Exit");
		System.out.print("Enter Option : ");
			int option = scanner.nextInt();
			EmployeeService employeeService = new EmployeeService();
			switch(option) {
	     	case 1:
				System.out.print("Enter Employee Id : ");
				int empId = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Enter Employee Name : ");
				String empName = scanner.nextLine();
				System.out.print("Enter Designation : ");
				String designation = scanner.nextLine();
				boolean saveResult = employeeService.saveEmployee(empId, empName, designation);

				if(saveResult) {
					System.out.println("Employee Saved Successfully");
				} else {
					System.out.println("Employee Not Saved");
				}
				System.out.println();
				break;

			case 2:
				System.out.print("Enter Employee Id : ");
				empId = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Enter Employee Name : ");
				empName = scanner.nextLine();
				System.out.print("Enter Designation : ");
				designation = scanner.nextLine();
				boolean updateResult = employeeService.updateEmployee(empId, empName, designation);

				if(updateResult) {
					System.out.println("Employee Updated Successfully");
				} else {
					System.out.println("Employee is Not Updated");
				}
				System.out.println();
				break;

			case 3:
				System.out.print("Enter Employee Id : ");
				empId = scanner.nextInt();
				Employee employee = employeeService.getEmployee(empId);
				if(employee != null) {
					System.out.println(employee.getEmpId());
					System.out.println(employee.getEmpName());
					System.out.println(employee.getDesignation());
				} else {
					System.out.println("Employee Not Found");
				}
				System.out.println();
				break;

			case 4:
				ArrayList<Employee> employeeList = employeeService.getAllEmployees();
				for(Employee emp : employeeList) {
					System.out.println(emp.getEmpId() + " " + emp.getEmpName() + " " + emp.getDesignation());
				}
				System.out.println();
				break;

			case 5:
				System.out.print("Enter Employee Id : ");
				empId = scanner.nextInt();
				boolean deleteResult = employeeService.deleteEmployee(empId);
				if(deleteResult) {
					System.out.println("Employee Deleted");
				} else {
					System.out.println("Employee Not Found");
				}
				System.out.println();
				break;
				
			case 6:
				scanner.close();
				return;

			default:
				System.out.println("Invalid Option");
				System.out.println();
			}
		}
	}
}
