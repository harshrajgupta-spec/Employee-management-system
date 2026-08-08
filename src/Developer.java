public class Developer extends Employee{
    int overtimeHours;

    Developer(String name, int id, double baseSalary, int overtimeHours) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    double calculateSalary(){
        return baseSalary + (overtimeHours * 500);
    }

    @Override
    void work(){
        System.out.println("Developing software...");
    }
}
