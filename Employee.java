package employeemgmt;

public class Employee {
    private String EmployeeID;
    private String EmployeeName;
    private int Age;    
    private String Department;
    private double Salary;
    public Employee(String employeeID, String employeeName, int age, String department, double salary) {
        this.EmployeeID = employeeID;
        this.EmployeeName = employeeName;
        this.Age = age;
        this.Department = department;
        this.Salary = salary;
    }
    String getEmployeeID() {
        return EmployeeID;
    }   
    String getEmployeeName() {
        return EmployeeName;
    }
    int getAge() {
        return Age;
    }
    String getDepartment() {
        return Department;
    }
    double getSalary() {
        return Salary;
    }
    void setName(String name){
        this.EmployeeName = name;
    }
    void setAge(int age){
        this.Age = age;
    }
    void setDepartment(String department){
        this.Department = department;
    }
    void setSalary(double salary){
        this.Salary = salary;
    }
    public String toString(){
        return "Employee ID: "+EmployeeID+"\nEmployee Name: "+EmployeeName+"\nAge: "+Age+"\nDepartment: "+Department+"\nSalary: "+Salary;
    }
}
