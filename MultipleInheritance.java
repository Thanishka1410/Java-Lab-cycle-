import java.util.Scanner;
import java.lang.String;
interface Area {
    void area();
}
interface Perimeter {
    void perimeter();
}
class Rectangle implements Area,Perimeter{
      int l,b;
      Rectangle(int l,int b){
          this.l=l;
          this.b=b;
      }
      public void area(){
           System.out.println("Area is:"+ l*b);
      }
      public void perimeter(){
           System.out.println("Perimeter is:"+ 2*(l+b));
      }
}
class MultipleInheritance{
    public static void main(String[] args){
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter length,breadth");
    	int l=sc.nextInt();
    	int b=sc.nextInt();
        Rectangle r=new Rectangle(l,b);
        r.area();
        r.perimeter();
    }
}
        
