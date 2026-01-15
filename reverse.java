// code for rotate the array from given point
class reverse{
    static void reverseArray(int arr[],int d){
       int left=0,right=d-1;
       while(left<right){
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
       }
       int left1=d,right1=arr.length-1;
       while(left1<right1){
        int temp=arr[left1];
        arr[left1]=arr[right1];
        arr[right1]=temp;
        left1++;
        right1--;
       }
       int left2=0,right2=arr.length-1;
       while(left2<right2){
        int temp=arr[left2];
        arr[left2]=arr[right2];
        arr[right2]=temp;
        left2++;
        right2--;
       }
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6,7};
        int d=3;
        reverseArray(arr,d);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
