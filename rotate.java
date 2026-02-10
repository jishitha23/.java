public class rotateArrayMaxDiff{
   public static void main(string[] args){
       int[]arr={1,2,3,4,5};
       int k=1;
       int N =arr.length;
       k=k%n;
       int[]rotated=new int[N];
       for (int i=0;i<N;i++){
           rotated[(i+k)%N=arr[i];
       }
       int maxDiff=0;
       for(int i=0;i<n-1;i++){
           int diff=math.abs(rotated[i]-rotated[i+1]);
           maxDiff=math.max(maxDiff,diff);
       }
       System.out.println("maximum absoulte Difference:" +maxDiff);
     }