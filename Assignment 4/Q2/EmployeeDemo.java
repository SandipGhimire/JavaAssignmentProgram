class Employee {
    protected int id;
    protected String name;
    protected double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }

    public void displayDetails() {
        System.out.println("ID          : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Salary      : " + salary);
        System.out.println("Bonus       : " + calculateBonus());
        System.out.println("Total Pay   : " + (salary + calculateBonus()));
        System.out.println("-------------------------------");
    }
}

class Manager extends Employee {
    private int teamSize;

    public Manager(int id, String name, double salary, int teamSize) {
        super(id, name, salary);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20 + (teamSize * 500);
    }

    @Override
    public void displayDetails() {
        System.out.println("[Manager]");
        super.displayDetails();
        System.out.println("Team Size   : " + teamSize);
        System.out.println("-------------------------------");
    }
}

class Developer extends Employee {
    private int projectsCompleted;

    public Developer(int id, String name, double salary, int projectsCompleted) {
        super(id, name, salary);
        this.projectsCompleted = projectsCompleted;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.10 + (projectsCompleted * 1000);
    }

    @Override
    public void displayDetails() {
        System.out.println("[Developer]");
        super.displayDetails();
        System.out.println("Projects    : " + projectsCompleted);
        System.out.println("-------------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new Manager(101, "Alice Sharma", 75000, 6);
        employees[1] = new Developer(102, "Rohan Gupta", 60000, 4);
        employees[2] = new Developer(103, "Priya Singh", 65000, 7);

        System.out.println("===== Employee Bonus Report =====\n");

        for (Employee emp : employees) {
            emp.displayDetails();
        }

        System.out.println("\n===== Demonstrating Method Overriding =====");
        for (Employee emp : employees) {
            System.out.println(emp.name + " (" + emp.getClass().getSimpleName() +
                    ") -> Bonus: " + emp.calculateBonus());
        }
    }
}
