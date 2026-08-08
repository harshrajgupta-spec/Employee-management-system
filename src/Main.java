public class Main {
       public static void main(String[] args){
           Employee e1 = new Developer("Rahul", 101, 50000, 10);
           Employee e2 = new Manager("Amit", 102, 70000, 15000);
           Employee e3 = new Intern("Priya", 103, 0, 12000);

           Employee[] employees = { e1, e2, e3 };

           for (Employee employee : employees) {
               employee.displayInfo();
               employee.login();
               employee.work();
               System.out.println("Salary : " + employee.calculateSalary());
               System.out.println("-----------------");
           }
       }
}
