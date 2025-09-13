import java.lang.String;
import java.util.Scanner;
abstract class Figure{
     double dim1;
     double dim2;
     Figure(double dim1,double dim2){
         this.dim1=dim1;
         this.dim2=dim2;
     }
     abstract double area();
}
class Rectangle extends Figure{
     Rectangle(double dim1,double dim2){
          super(dim1,dim2);
     }
     double area(){
        return dim1*dim2;
     }
}
class Triangle extends Figure{
     Triangle(double dim1,double dim2){
          super(dim1,dim2);
     }
     double area(){
        return 0.5*dim1*dim2;
     }
}
class AreaOfShapes{
       public static void main(String [] args){
            Scanner sc=new Scanner(System.in);
            int dim1,dim2;
            dim1=sc.nextInt();
            dim2=sc.nextInt();
            Rectangle r=new Rectangle(dim1,dim2);
            Triangle t=new Triangle(dim1,dim2);
            Figure f;
            f=r;
            System.out.println("Area of rectangle="+f.area());
            f=t;
            System.out.println("Area of triangle="+f.area());
       }
}
                
