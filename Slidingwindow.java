import java.until.Scanner;
class SlidingwindowMax{
   public static void main(string[] args){
       Scanner sc=new Scanner(System.in);
System.out.println("enter the size of array");
       int n=sc.nextInt();
       int[] nums=new int[n];
System.out.println("enter array values")
       for(int i=0;i<n;i++){
          nums[i]=sc.nextInt();
       }
System.out.println("enter Window size");
      int k=sc.nextInt()
      int[] result=new int[n-k+1];
      for(int i=0;i<=n-k;i++){
         int max=nums[i];
         for(int j=i;j<i+k;j++){
             if(nums[j]>max){
                max=nums[j];
             }
         }
         result[i]=max;
      }
      for(int i=0;i<result.length;i++){
          System.ot.print(Result[i]+" ");
      }
   }
}
