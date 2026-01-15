// solution 1
class moveZeo {
    public static void func(int arr[]){
        for(int i=0;i<arr.length;i++){
           for(int j=i+1;j<arr.length;j++){
               if(arr[i]==0 &&arr[j]!=0){
                   int temp=arr[i];
                   arr[i]=arr[j];
                   arr[j]=temp;
               }
           }
        }
    }
    public static void main(String args[]){
        int arr[]={10,5,0,0,8,0,9,0};
        func(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

// solution 2

class Demo{
    public static void func(int arr[]){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[count];
                arr[count]=arr[i];
                arr[i]=temp;
                count++;
            }
        }
    }
    public static void main(String args[]){
        int arr[]={10,8,0,0,12,0};
        func(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}