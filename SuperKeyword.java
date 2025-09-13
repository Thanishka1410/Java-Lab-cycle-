import java.lang.String;
class Employee{
    int empId;
    String name;
    double baseSalary;
    Employee(int empId,String name,double baseSalary){
           this.empId=empId;
           this.name=name;
           this.baseSalary=baseSalary;
    }
    void printEmployeeDetails(){
           System.out.println("Emp ID:"+empId);
           System.out.println("Emp name:"+name);
           System.out.println("Emp BaseSalary:"+baseSalary);
    }
}
class Manager extends Employee{
   int teamSize;
   String department;
   Manager(int empId,String name,double baseSalary,int teamSize,String department){
          super(empId,name,baseSalary);
          this.teamSize=teamSize;
          this.department=department;
  }
  void printManagerDetails(){
           super.printEmployeeDetails();
           System.out.println("Manager Team size:"+teamSize);
           System.out.println("Manager Department:"+department);
  }
}
class SeniorManager extends Manager{
     String region;
     int yearOfExperience;
     SeniorManager(int empId,String name,double baseSalary,int teamSize,String department,String region,int yearOfExperience){
          super(empId,name,baseSalary,teamSize,department);
          this.region=region;
          this.department=department;
    }
    void printSeniorManagerDetails(){
          super.printManagerDetails();
          System.out.println("Senior Manager region:"+region);
          System.out.println("Senior manager department:"+department);
    }
}
class SuperKeyword{
    public static void main(String[] args){
         SeniorManager s1=new SeniorManager(101,"Thanishka",1500000,6,"Development","Chennai",2);
         s1.printSeniorManagerDetails();
    }
}
  
           

           
