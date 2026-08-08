abstract class Employee {
      protected String name;
      protected int id;
      protected double baseSalary;
    Employee(String name, int id, double baseSalary){
           this.name=name;
           this.id=id;
           this.baseSalary=baseSalary;
    }
    void displayInfo(){
         System.out.println("Name: "+name);
         System.out.println("ID: "+id);
         System.out.println("Base Salary: "+baseSalary);
    }
    void login(){
        System.out.println(name+" logged into the system.");
    }
    abstract double calculateSalary();
    abstract void work();
}
