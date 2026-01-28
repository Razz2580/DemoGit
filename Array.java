import java.util.Arrays;

class Array{
//
//    public static void FindMinMa(int[]arr){
//        int min=arr[0];
//        int max =arr[0];
//
//        for(int num:arr){
//            if(num<min) min =num;
//            if(num>max) max=num;
//        }
//
//        System.out.print("min :"+ min+"max:" +max);
//    }
//
//    public static int [] reverseArray(int[]arr){
//        int start=0,end=arr.length-1;
//        while(start<end){
//            int temp=arr[start];
//            arr[start]=arr[end];
//            arr[end]=temp;
//            start++; end--;
//        }
//      return arr;
//    }

//    public static int [] reverseS(int [] arr){
//        int len= arr.length;
//        int n= Math.floorDiv(len,2);
//        int temp;
//        for(int i=0;i<n;i++){
//            temp=arr[len-1-i];
//            arr[len-1-i]=arr[i];
//            arr[i]= temp;
//
//        }
//        return arr;
//    }

    public static int findMax(int[] arr) {

        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min= arr[i];
            }
        }
        return min;
    }

    public static int sum(int[]arr){
        int sum=0;

        for(int n=0; n<arr.length;n++){
            sum+= arr[n];
        }
        return sum;
    }

    public static int[] countEvenOdd(int []arr){
        int countEv=0;
        int countOdd=0;

       for(int i=0;i<arr.length;i++){
           if(arr[i]%2==0){
               countEv++;
           }else {
               countOdd++;
           }
       }

        return new int[]{countEv,countOdd};
    }


    public static int findSecLar(int []arr){
        int max= Integer.MIN_VALUE;
        int secMax= Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                secMax=max;
                max=arr[i];
            }else if(arr[i]>secMax) secMax= arr[i];
        }
        return secMax;
    }






    public static void main(String[] args) {

        int [] arr= {2,3,43,14,32};



      int secLargest= findSecLar(arr);
        System.out.println(secLargest);

    }

}