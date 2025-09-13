import java.util.Scanner;
class sumofele{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int size=sc.nextInt();
        int[]array=new int[size];
        for(int i=0;i<=size-1;i++)
           array[i]=sc.nextInt();
        int sum=sum(array);
        System.out.println("sum is "+sum);
        
    }
    public static int sum(int[] array){
      int sum=0;
      for(int i=0;i<array.length;i++)
          sum=sum+array[i];
      return sum;
}
}
