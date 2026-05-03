package employeemgmt;

import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Map<String, Employee> employeeMap = new HashMap<>();
    public static void main(String[]args){
        while(true){
            System.out.println("Welcome to Employee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee"); 
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            int ch = sc.nextInt();
            switch(ch){
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployee();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    static void addEmployee(){
        System.out.println("Enter Employee ID: ");
        String id=sc.next();
        System.out.println("Enter Employee Name: ");
        String name=sc.next();
        System.out.println("Enter Employee Age: ");
        int age=sc.nextInt();  
        System.out.println("Enter Employee Department: ");
        String dept=sc.next();
        System.out.println("Enter Employee Salary: ");
        double salary=sc.nextDouble();
        Employee emp = new Employee(id,name,age,dept,salary);
        employeeMap.put(id, emp);
        System.out.println("Employee added successfully");
    }
    static void viewEmployee(){
        System.out.println("Enter Employee ID to view: ");
        String id = sc.next();
        if(employeeMap.containsKey(id)){
            System.out.println(employeeMap.get(id).toString());
        }
        else{
            System.out.println("Employee not found");
        }
    }
    static void updateEmployee(){
        System.out.println("Enter Employee ID to update: ");
        String id = sc.next();
        sc.nextLine(); // Consume newline
        if(employeeMap.containsKey(id)){
            Employee emp = employeeMap.get(id);
            System.out.println("Enter new name: ");
            String name = sc.nextLine();
            System.out.println("Enter new age: ");
            String age = sc.nextLine();
            System.out.println("Enter new department: ");
            String dept = sc.nextLine();
            System.out.println("Enter new salary: ");
            String salary = sc.nextLine();
            if(!name.isEmpty()){
                emp.setName(name);
            }
            if(!age.isEmpty()){
                emp.setAge(Integer.parseInt(age));
            }
            if(!dept.isEmpty()){
                emp.setDepartment(dept);
            }
            if(!salary.isEmpty()){
                emp.setSalary(Double.parseDouble(salary));
            }
            System.out.println("Employee updated successfully");
        }
        else{
            System.out.println("Employee not found");
        }
    }
    static void deleteEmployee(){
        System.out.println("Enter Employee ID to delete: ");
        String id = sc.next();
        if(employeeMap.containsKey(id)){
            employeeMap.remove(id);
            System.out.println("Employee deleted successfully");
        }
        else{
            System.out.println("Employee not found");
        }
    }
}
