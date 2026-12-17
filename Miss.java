import java.util.*;
public class Miss{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int sum=n*(n+1)/2;
        int arr_sum=0;
        int arr[]=new int[n];
        for(int i=0;i<n-1;i++){
            arr[i]=s.nextInt();
            arr_sum=arr_sum+arr[i];
        }
        int miss_value=sum-arr_sum;
        System.out.println(miss_value);
    }
}