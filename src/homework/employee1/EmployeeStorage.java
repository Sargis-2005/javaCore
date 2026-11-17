package homework.employee1;

import homework.employee1.Employee1;
import homework.employee1.exception.DuplicateEmployeeException;
import homework.employee1.exception.EmployeeNotFoundException;

public class EmployeeStorage {
    private Employee1[] employees = new Employee1[10];
    private int size;

    public void addEmployee1(Employee1 employee1) throws DuplicateEmployeeException {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getEmployeeId().equals(employee1.getEmployeeId())) {
                throw new DuplicateEmployeeException("Employee with ID  " + employee1.getEmployeeId() + " already exists!");
            }

        }
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee1;
    }

    private void extend() {
        Employee1[] temp = new Employee1[employees.length + 10];
        for (int i = 0; i < employees.length; i++) {
            temp[i] = employees[i];
        }
        employees = temp;
    }

    public Employee1 getByID(String id) throws EmployeeNotFoundException {
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getEmployeeId().equals(id)) {
                return employees[i];
            }

        }
       throw new EmployeeNotFoundException("Employee with ID '" + id + "' not found.");
    }

    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);

        }
        System.out.println();
    }

    public void printByCompanyName(String name) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getCompany1() != null && employees[i].getCompany1().getName().equals(name)) {
                System.out.println(employees[i]);
                found = true;
            }

        }
        if (!found) {
            System.out.println("No employees found for company name" + name);
        }
    }

    public void printByCompanyId(String id) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i] != null && employees[i].getCompany1() != null && employees[i].getCompany1().getCompanyId().equals(id)) {
                System.out.println(employees[i]);
                found = true;
            }

        }
        if (!found) {
            System.out.println("No employees found for company id" + id);
        }
    }
    public void printByStatus(EmployeeStatus status) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i]!=null&&employees[i].getEmployeeStatus()==status){
                System.out.println(employees[i]);
                found=true;
            }

        }if (!found){
            System.out.println("No employees found with status " + status );
        }
    }
    public void printByDepartment(Department department) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i]!=null&&employees[i].getDepartment()==department){
                System.out.println(employees[i]);
                found = true;
            }

        }
        if (!found){
            System.out.println("No employees found in department " + department);
        }
    }

}
