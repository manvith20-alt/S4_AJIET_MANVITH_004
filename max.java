class max{
    public static void main(){
        int max=0;
        int [] arr = {18,7,12,15,20};
        int min =arr[0];
        //n = arr.lenght();
        for(int i : arr){
            if(i>max){
                max=i;
            }
            if(i<min){
                min=i;
            }
        }
        System.out.println("Largest element is : " +max);
        System.out.println("Smallest element is : " +min);
    }
}