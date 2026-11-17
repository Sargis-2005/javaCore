package homework.employee1;

import homework.employee1.exception.CompanyNotFoundException;
import homework.employee1.exception.DuplicateEmployeeException;
import homework.employee1.exception.EmployeeNotFoundException;
import homework.employee1.exception.InvalidSalaryException;

import java.util.Scanner;

public class EmployeeDemo {
    private static Scanner scanner = new Scanner(System.in);
    private static CompanyStorage companyStorage = new CompanyStorage();
    private static EmployeeStorage employeeStorage = new EmployeeStorage();

    static void main() {
        boolean isRun = true;
        while (isRun) {
            printcommand();
            String command = scanner.nextLine();
            switch (command) {
                case "0":
                    isRun = false;
                    System.out.println("Program finished");
                    break;
                case "1":
                    addEmploye();
                    break;
                case "2":
                    employeeStorage.printAll();
                    break;
                case "3":
                    searchEmployeByID();
                    break;
                case "4":
                    searchEmployeesByCompanyName();
                    break;
                case "5":
                    addCompany();
                    break;
                case "6":
                    companyStorage.printAll();
                    break;
                case "7":
                    searchCompanyById();
                    break;
                case "8":
                    printEmployeesByCompanyId();
                    break;
                case "9":
                    changeEmployeeCompany();
                    break;
                case "10":
                    printEmployeeCompany();
                    break;
                case "11":
                    changeEmployeeStatus();
                    break;
                case "12":
                    searchEmployeesByStatus();
                    break;
                case "13":
                    searchEmployeesByDepartment();
                    break;
                case "14":
                    changeEmployeeSalary();
                    break;
                case "15":
                    printAvailableStatuses();
                    break;
                case "16":
                    printAvailableDepartments();
                    break;
                default:
                    System.out.print("invalid command please try again");
                    break;


            }
        }
    }

    private static void changeEmployeeStatus() {
        System.out.println("Please input employee Id");
        String employeeId = scanner.nextLine();
        try {
            Employee1 employee1 = employeeStorage.getByID(employeeId);
            System.out.println("Status" + employee1.getEmployeeStatus());
            System.out.println("Please input new status");
            String statusStr = scanner.nextLine();
            EmployeeStatus newStatus = EmployeeStatus.valueOf(statusStr.toUpperCase());
            employee1.setEmployeeStatus(newStatus);
            System.out.println("Employee status successfully updated.");
        }catch (EmployeeNotFoundException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    private static void changeEmployeeSalary() {
        System.out.println("Please input employee Id");
        String employeeId = scanner.nextLine();
        try {
            Employee1 employee1 = employeeStorage.getByID(employeeId);
            System.out.println("Salary " + employee1.getSalary() );
            System.out.println("Please input new salary");
            double newSalary = Double.parseDouble(scanner.nextLine());
            employee1.setSalary(newSalary);
            System.out.println("Salary successfully updated.");
        }catch (EmployeeNotFoundException | NumberFormatException | InvalidSalaryException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printAvailableDepartments() {
        System.out.println("Available department");
        for (Department department : Department.values()) {
            System.out.println(department);

        }
    }

    private static void printAvailableStatuses() {
        System.out.println("Available status");
        for (EmployeeStatus status:EmployeeStatus.values() ) {
            System.out.println(status);

        }
    }

    private static void searchEmployeesByDepartment() {
        System.out.print("Please input Department");
        String departmentStr = scanner.nextLine();
        try {
           Department department = Department.valueOf(departmentStr.toUpperCase());
           employeeStorage.printByDepartment(department);
        }catch (IllegalArgumentException e){
            System.out.println("invalid department");
        }
    }

    private static void searchEmployeesByStatus() {
        System.out.print("please input Status( ACTIVE,ON_LEAVE, INACTIVE, FIRED");
        String statusStr = scanner.nextLine();
        try {
            EmployeeStatus status = EmployeeStatus.valueOf(statusStr.toUpperCase());
            employeeStorage.printByStatus(status);
        }catch (IllegalArgumentException e){
            System.out.print("invalid status");
        }
    }

    private static void printEmployeeCompany() {
        System.out.println("Enter employee ID");
        String employeeId = scanner.nextLine();
        try {


        Employee1 employee1 = employeeStorage.getByID(employeeId);
        if (employee1 != null && employee1.getCompany1() != null) {
            System.out.println("Employee" + employee1.getName() + " " + employee1.getSurname());
            System.out.println("Company information " + employee1.getCompany1());
        }
        } catch (EmployeeNotFoundException e){
            System.out.print(e.getMessage());
        }
    }

    private static void changeEmployeeCompany() {
        System.out.println("Enter employee ID");
        String emloyeeId = scanner.nextLine();
        try {
            Employee1 employee1 = employeeStorage.getByID(emloyeeId);

            if (employee1.getCompany1() != null) {
                System.out.println("Company: " + employee1.getCompany1().getName());
            } else {
                System.out.println("Company not found");
            }

            System.out.println("Enter new company ID");
            String newCompanyID = scanner.nextLine();

            Company1 newCompany1 = companyStorage.getByID(newCompanyID);
            employee1.setCompany1(newCompany1);
            System.out.println("Employee company successfully changed!");
            System.out.println("New company: " + newCompany1.getName());

        } catch (EmployeeNotFoundException | CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }


    private static void printEmployeesByCompanyId() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();
        employeeStorage.printByCompanyId(id);
    }

    private static void searchCompanyById() {
        System.out.println("Enter company ID");
        String id = scanner.nextLine();
        try {
            System.out.println(companyStorage.getByID(id));
        } catch (CompanyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void addCompany() {
        System.out.println("Please input company id,name,industry,country");
        String companyData = scanner.nextLine();
        String[] companyDataArr = companyData.split(",");
        Company1 company1 = new Company1(companyDataArr[0],
                companyDataArr[1],
                companyDataArr[2],
                companyDataArr[3]);
        companyStorage.addCompany(company1);
        System.out.println("Company added!!");
    }

    private static void searchEmployeesByCompanyName() {
        System.out.println("Enter company name");
        String companyName = scanner.nextLine();
        employeeStorage.printByCompanyName(companyName);
    }

    private static void addEmploye() {
        System.out.println("please department (ENGINEERING, HR, SALES, MARKETING, FINANCE, SUPPORT),name,surname,employee id,salary,position,company id");
        String employeeData = scanner.nextLine();
        String[] employeeDataArr = employeeData.split(",");
        try {
            Department department = Department.valueOf(employeeDataArr[0].toUpperCase());
            String name = employeeDataArr[1];
            String surname = employeeDataArr[2];
            String employeeId = employeeDataArr[3];
            double salary = Double.parseDouble(employeeDataArr[4]);
            String position = employeeDataArr[5];
            Company1 company1 = companyStorage.getByID(employeeDataArr[6]);

            Employee1 employee1 = new Employee1(
                    EmployeeStatus.ACTIVE,
                    department,
                    name,
                    surname,
                    employeeId,
                    salary,
                    company1,
                    position
            );
            employeeStorage.addEmployee1(employee1);
            System.out.println("Employee added!!");
        } catch (IllegalArgumentException | CompanyNotFoundException | DuplicateEmployeeException | InvalidSalaryException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printcommand() {
        System.out.println("Please input 0 for Exit ");
        System.out.println("Please input 1 for add employee");
        System.out.println("Please input 2 for print all employee");
        System.out.println("Please input 3 for search Employee by ID");
        System.out.println("Please input 4 for search Employee by company name");
        System.out.println("Please input 5 for add company");
        System.out.println("Please input 6 for print all companies");
        System.out.println("Please input 7 for search company by Id");
        System.out.println("Please input 8 for print Employees by company Id");
        System.out.println("Please input 9 for change Employee company");
        System.out.println("Please input 10 for print Employee company");
        System.out.println("Please input 11 forCHANGE EMPLOYEE STATUS");
        System.out.println("Please input 12 for SEARCH EMPLOYEES BY STATUS");
        System.out.println("Please input 13 for SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("please input 14 for CHANGE EMPLOYEE SALARY");
        System.out.println("Please input 15 for PRINT AVAILABLE STATUSES");
        System.out.println("Please input 16 for PRINT AVAILABLE DEPARTMENTS");
    }

    private static void searchEmployeByID() {
        System.out.println("Please input employee id");
        String id = scanner.nextLine();
        try {
            System.out.println(employeeStorage.getByID(id));
        } catch (EmployeeNotFoundException e) {
            System.out.print(e.getMessage());
        }


    }
}
