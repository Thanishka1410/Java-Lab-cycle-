import java.util.Scanner;
import java.lang.*;
import java.lang.String;
class Employee{
    int empId;
    String name;
    Employee(int empId,String name){
        this.empId=empId;
        this.name=name;
    }
    void displayDetails(){
       System.out.println("EmpID:"+empId);
       System.out.println("Emp name"+name);
    }
}
class Teacher extends Employee{
        String subject;
        Teacher(int empId,String name,String subject){
              super( empId, name);
              this.subject=subject;
        }
        void displayDetails(){
             System.out.println("EmpID:"+empId);
             System.out.println("Emp name:"+name);
             System.out.println("Subject:"+subject);
        }
}
class SingleInheritance{
       public static void main(String[] args){
               Scanner sc=new Scanner(System.in);
               System.out.println("Enter ID");
               int empId=sc.nextInt();
               sc.nextLine();
               System.out.println("Enter employee name");
               String name=sc.nextLine();
               System.out.println("Enter subject");
               String subject=sc.nextLine();
               Teacher T=new Teacher(empId,name,subject);
               T.displayDetails();
       }
}

       
