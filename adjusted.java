import java.until.*;
class adjustedSum{
    public startic void main(string[] arga){
    int sum=0;
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the size of array");
       int n=sc.nextInt();
       int[] nums=new int[n];
   System.out.println("enter array values")
   for(int i=0;i<n;i++){
       arr[i]=sc.nextInt();
       }
   for(int i=0;i<n;i++){
       if(arr[i]%2==0){
          sum+=arr[i];//even number
       }else{
          sum-=arr[i];//odd    number
       }
     }
     System.out.println('finak adjusted Sum:" + sum);
   }