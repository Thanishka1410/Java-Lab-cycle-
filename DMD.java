import java.lang.String;
class A{
   void callMe(){
       System.out.println("callme of class A");
   }
}
class B{
   void callMe(){
       System.out.println("callme of class B");
   }
}
class C{
   void callMe(){
       System.out.println("callme of class C");
   }
}
class DMD{
   public static void main(String[] args){
       A a=new A();
       B b=new B();
       C c=new C();
       A r;
       r=a;
       r.callMe();
       B r;
       r=b;
       r.callMe();
       C r;
       r.callMe();
  }
}
