public class Largestnum{
    public static void main(String[]args){
        int arr[]={1,5,6,8,2,7};
        int largest=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i]; 
            }
        }
        System.out.println(largest);
 int  secondlargest=-1;
   for(int i=0;i<arr.length;i++){
    if(arr[i]>secondlargest&&arr[i]!=largest){
        secondlargest=arr[i];
    }
}
    System.out.println(secondlargest);
   }
 }
