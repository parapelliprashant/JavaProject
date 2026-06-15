public class Employee {

    private int employee_Id;
    private String employee_Name;
    private double employee_Salary;
    private String employee_Department;
    private LocalDate employee_JoiningDate;

    public Employee(int employee_Id, String employee_Name, double employee_Salary, String employee_Department,
            LocalDate employee_JoiningDate) {
        this.employee_Id = employee_Id;
        this.employee_Name = employee_Name;
        this.employee_Salary = employee_Salary;
        this.employee_Department = employee_Department;
        this.employee_JoiningDate = employee_JoiningDate;
    }

    public int getEmployee_Id() {
        return employee_Id;
    }

    public void setEmployee_Id(int employee_Id) {
        this.employee_Id = employee_Id;
    }

    public String getEmployee_Name() {
        return employee_Name;
    }

    public void setEmployee_Name(String employee_Name) {
        this.employee_Name = employee_Name;
    }

    public double getEmployee_Salary() {
        return employee_Salary;
    }

    public void setEmployee_Salary(double employee_Salary) {
        this.employee_Salary = employee_Salary;
    }

    public String getEmployee_Department() {
        return employee_Department;
    }

    public void setEmployee_Department(String employee_Department) {
        this.employee_Department = employee_Department;
    }

    public LocalDate getEmployee_JoiningDate() {
        return employee_JoiningDate;
    }

    public void setEmployee_JoiningDate(LocalDate employee_JoiningDate) {
        this.employee_JoiningDate = employee_JoiningDate;
    }

    @Override
    public String toString() {
        return "Employee [employee_Id=" + employee_Id + ", employee_Name=" + employee_Name + ", employee_Salary="
                + employee_Salary + ", employee_Department=" + employee_Department + ", employee_JoiningDate="
                + employee_JoiningDate + "]";
    }

    static List<Employee> employeeList = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        employeeList.add(new Employee(1, "Prashant", 25000, "HR", LocalDate.of(2026, 02, 02)));
        employeeList.add(new Employee(2, "Prince", 45500, "SALES", LocalDate.now()));
        employeeList.add(new Employee(3, "Abhishek", 32000, "DEVOPS", LocalDate.now()));

        while (true) {

            displayMenu();

            System.out.println("Enter Your Choice :");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployee();
                case 3 -> deleteEmployee();
                case 4 -> searchEmployee();
                case 5 -> updateEmployee();
                case 6 -> findHighestEmployee();
                case 7 -> groupEmployeesByDepartment();
                case 8 -> sortBySalary();
                case 9 -> searchEmployeeByJoiningdate();
                case 10 -> countEmployeesDepartmentwise();
            }
            ;
        }

    }

    // display menu

    public static void displayMenu() {

        System.out.println("Welcome To Employee Mangement System");
        System.out.println("Press 1 to Add Employee :");
        System.out.println("Press 2 to view All Employee :");
        System.out.println("Press 3 to delete Employee :");
        System.out.println("Press 4 to search Employee :");
        System.out.println("press 5 to update Empolyee By id");
        System.out.println("press 6 to Find Highest Paid Employee");
        System.out.println("press 7 to Group Employee by Department");
        System.out.println("press 8 to sort employee based on salary");
        System.out.println("press 9 to sort employee based on Joining Date");
        System.out.println("press 10 to Count Employees Department Wise");

    }

    // add employee

    public static void addEmployee() {

        System.out.println("Enter Employee ID :");
        int id = scanner.nextInt();
        System.out.println("Enter Employee Name");
        String name = scanner.nextLine();
        scanner.next();
        System.out.println("Enter Employee Salary");
        double salary = scanner.nextDouble();
        System.out.println("Enter Employee Department");
        String department = scanner.nextLine();
        scanner.next();
        LocalDate date = LocalDate.now();

        employeeList.add(new Employee(id, name, salary, department, date));

        System.out.println("Employee Added SucessFully ");

    }

    // view all employee

    public static void viewAllEmployee() {

        for (Employee employee : employeeList) {

            System.out.println(employee);
        }

    }

    // custom exception

    static class EmployeeNotFoundException extends RuntimeException {

        public EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    // delete employee
    public static void deleteEmployee() {

        System.out.println("Enter the Employee Id To be Deleted");

        int deleteEmployee_id = scanner.nextInt();

        boolean isDeleted = employeeList.removeIf(emp -> emp.getEmployee_Id() == deleteEmployee_id);

        if (isDeleted) {

            System.out.println("Employee Deleted SucesFully");

        } else {
            throw new EmployeeNotFoundException("Employee Not Found");
        }
    }

    // searchemployee

    public static Employee searchEmployee() {

        System.out.println("Enter Employee Id :");
        int searchId = scanner.nextInt();

        Employee searchingEmployee = employeeList.stream().filter(emp -> emp.employee_Id == searchId).findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("EMployee Not Found"));
        System.out.println(searchingEmployee);
        return searchingEmployee;

    }

    // update employee

    public static void updateEmployee() {

        System.out.println("Enter thr Employee id you want to upload");
        int updateId = scanner.nextInt();
        scanner.nextLine();

        boolean isfound = false;

        for (Employee employee : employeeList) {

            if (employee.getEmployee_Id() == updateId) {

                System.out.println("Enter the updated Name");
                String updatedName = scanner.nextLine();
                employee.setEmployee_Name(updatedName);

                System.out.println("Enter the updated Department");
                String updatedepartment = scanner.nextLine();
                employee.setEmployee_Department(updatedepartment);

                System.out.println("Enter the updated Salary");
                Double updateSalary = scanner.nextDouble();
                employee.setEmployee_Salary(updateSalary);

                System.out.println("Employee Details Updated Successfully");
                isfound = true;
                break;

            }

        }
        if (!isfound) {
            throw new EmployeeNotFoundException("Details not Found");
        }
    }

    // find highest salaried employee

    public static Optional<Employee> findHighestEmployee() {

        Optional<Employee> highestSalary = employeeList.stream()
                .max(Comparator.comparing(Employee::getEmployee_Salary));
        System.out.println(highestSalary);
        return highestSalary;
    }

    // group employees by department

    public static List<Employee> groupEmployeesByDepartment() {

        System.out.println("Enter Employee Department");
        scanner.nextLine();
        String groupDepartment = scanner.nextLine().trim();

        List<Employee> groupByDepartment = employeeList.stream()
                .filter(emp -> emp.getEmployee_Department().equalsIgnoreCase(groupDepartment))
                .collect(Collectors.toList());
        System.out.println(groupByDepartment);

        return groupByDepartment;
    }

    // sort by salary

    public static List<Employee> sortBySalary() {
        List<Employee> sortSalary = employeeList.stream()
                .sorted(Comparator.comparingDouble(Employee::getEmployee_Salary)).collect(Collectors.toList());
        System.out.println(sortSalary);
        return sortSalary;
    }

    // count employeedepartment wise
    public static long countEmployeesDepartmentwise() {

        System.out.println("Enter the Department you want to search");

        scanner.nextLine();

        String countdepartmentwise = scanner.nextLine();

        long countDepartment = employeeList.stream()
                .filter(emp -> emp.getEmployee_Department().equalsIgnoreCase(countdepartmentwise))
                .count();
        System.out.println(countDepartment);
        return countDepartment;
    }

    public static List<Employee> searchEmployeeByJoiningdate() {
        System.out.println("Enter the Employee Joining date");
        scanner.nextLine();
        String input = scanner.nextLine();

        LocalDate date = LocalDate.parse(input);

        List<Employee> joiningDate = employeeList.stream().filter(emp -> emp.employee_JoiningDate.equals(date))
                .collect(Collectors.toList());

        System.out.println(joiningDate);
        return joiningDate;

    }

}
