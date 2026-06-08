
class Employee {
    String employeeName;
    static int count = 0;

    Employee(String employeeName) {
        this.employeeName = employeeName;
        count++;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Ravi");
        Employee e2 = new Employee("Priya");
        Employee e3 = new Employee("Arun");

        System.out.println("Total Employees: " + count);
    }
}