public class Manager extends Employee{
      double bonus;

      Manager(String name, int id, double baseSalary, double bonus){
                super(name, id, baseSalary);
                this.bonus=bonus;
      }

      @Override
      double calculateSalary(){
          return baseSalary + bonus;
      }

      @Override
      void work(){
          System.out.println("Managing the team...");
      }

}
