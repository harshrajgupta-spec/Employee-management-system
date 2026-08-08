public class Intern extends Employee{
    int stipend;

    Intern(String name, int id, double baseSalary, int stipend){
        super(name, id, baseSalary);
        this.stipend=stipend;
    }
    @Override
    double calculateSalary(){
        return stipend;
    }

    @Override
    void work(){
        System.out.println("Learning and assisting...");
    }

}
