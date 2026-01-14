package in.Vanshcoding;

public class TestEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee("Vansh Goel", 20, 30000);
        System.out.println(emp.getEmployeeDetails());
        emp.setName("Golu");
        System.out.println(emp.getEmployeeDetails());
    }

}
