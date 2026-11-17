package homework.employee1;

import homework.employee1.exception.InvalidSalaryException;

import java.util.Objects;

public class Employee1 {
    private EmployeeStatus employeeStatus;
    private Department department;
    private String name;
    private String surname;
    private String employeeId;
    private double salary;
    private Company1 company1;
    private String position;

    public Employee1(EmployeeStatus employeeStatus, Department department, String name, String surname, String employeeId, double salary, Company1 company1, String position) {
        if (salary<=0){
            throw new InvalidSalaryException("invalid salary price");
        }
        this.employeeStatus = EmployeeStatus.ACTIVE;
        this.department = department;
        this.name = name;
        this.surname = surname;
        this.employeeId = employeeId;
        this.salary = salary;
        this.company1 = company1;
        this.position = position;
    }

    public EmployeeStatus getEmployeeStatus() {
        return employeeStatus;
    }

    public void setEmployeeStatus(EmployeeStatus employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary<=0){
            throw new InvalidSalaryException("invalid salary price");
        }
        this.salary = salary;
    }

    public Company1 getCompany1() {
        return company1;
    }

    public void setCompany1(Company1 company1) {
        this.company1 = company1;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee1 employee1 = (Employee1) o;
        return Objects.equals(employeeId, employee1.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(employeeId);
    }

    @Override
    public String toString() {
        return "Employee1{" +
                "employeeStatus=" + employeeStatus +
                ", department=" + department +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", salary=" + salary +
                ", company1=" + company1 +
                ", position='" + position + '\'' +
                '}';
    }
}
