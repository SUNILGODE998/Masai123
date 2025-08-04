import java.util.Date;

public class Employee {
    String employeeName="Sunil";
    String employeeDesignation="BackEnd Dev";
    int employeeSalary=30000;
    String employeeDOB="03/11/2003";
    String employeeAddress="Mumbai";


    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeDesignation() {
        return employeeDesignation;
    }

    public void setEmployeeDesignation(String employeeDesignation) {

        this.employeeDesignation = employeeDesignation;
    }

    public int getEmployeeSalary() {

        return employeeSalary;
    }

    public void setEmployeeSalary(int employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeDOB() {
        return employeeDOB;
    }

    public void setEmployeeDOB(String employeeDOB) {
        this.employeeDOB = employeeDOB;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", employeeDesignation='" + employeeDesignation + '\'' +
                ", employeeSalary=" + employeeSalary +
                ", employeeDOB='" + employeeDOB + '\'' +
                ", employeeAddress='" + employeeAddress + '\'' +
                '}';
    }

    public void printEmployee(int noOfTimes){
        for (int i = 0; i < 10; i++) {
            System.out.println(employeeSalary);
        }
    }
}
