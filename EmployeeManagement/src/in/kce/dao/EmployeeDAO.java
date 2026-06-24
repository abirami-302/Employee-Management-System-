package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query="insert into employee values(?,?,?)";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		return false;
			
				
		
	}
	//update Employee
	public boolean updateEmployee(Employee employee) {
		Connection connection=DBUtil.getConnection();
		String query="update employee set empid=? , empname=? , designation=?  where empid=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			preparedStatement.setInt(4, employee.getEmpId());
			int row=preparedStatement.executeUpdate();
			
			if(row>=1) {
				return true;
			}			
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		return false;
	}
	
	//delete Employee
	public boolean deleteEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String query="delete from employee where empid=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, empId);
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}	
		} catch (SQLException e) {			
			e.printStackTrace();
		}		
		return false;
		
	}
	
	//fetch one employee
	public Employee getEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String query="select * from employee where empid=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, empId);
			ResultSet resultSet = preparedStatement.executeQuery();
			if(resultSet.next()) {
				Employee employee = new Employee();
			    employee.setEmpId(resultSet.getInt("empid"));
			    employee.setEmpName(resultSet.getString("empname"));
			    employee.setDesignation(resultSet.getString("designation"));

			    return employee;
			}
		} catch (SQLException e) {			
			e.printStackTrace();
		}		
		return null;
		
	}
	
	//fetch all employees
	public ArrayList<Employee> getAllEmployees() {
		Connection connection = DBUtil.getConnection();
		String query = "select * from employee";
		ArrayList<Employee> employeeList = new ArrayList<Employee>();

		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultSet = preparedStatement.executeQuery();

			while(resultSet.next()) {
				Employee employee = new Employee();
				employee.setEmpId(resultSet.getInt("empid"));
				employee.setEmpName(resultSet.getString("empname"));
				employee.setDesignation(resultSet.getString("designation"));
				employeeList.add(employee);
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}

		return employeeList;
	}
}
