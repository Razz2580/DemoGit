public class Exerciese {

    public static int sumOfAll(int[] arr){
        int sum=0;
        for(int i = 0; i<= arr.length-1; i++){
            sum+=arr[i];
        }
        return sum;
    }

    public static int maxEle(int [] arr){
        int max=0;
        for (int j : arr) {
            if (j > max) {
                max = j;
            }
        }
        return max;
    }

    public static int[] oddNum(int []arr){
        int[] odd =new int[4];
        int j=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2!=0){
                odd[j++]=arr[i];
            }

        }
        return odd;
    }

    public static int[] duplicates(int[]arr){
        int []dupEl=new int[2];
        int k=0;
        for (int i = 0; i < arr.length-1; i++) {
            int same=arr[i];
            for(int j=i+1;j<arr.length;j++){
                if(same==arr[j]){
                    dupEl[k++]=arr[j];
                }
            }
        }
        return dupEl;
    }

    public static void printPattern(){
        for (int i=1;i<=5;i++){
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static int squareOfNu(int num){
        return num*num;
    }

    public static int findFac(int num){
        int fac=1;
        for (int i = 1; i <= num; i++) {
            fac=fac*i;
        }
        return fac;
    }



    public static void main(String[] args){
      int[] arr = {2,4,2,5,7,5,3,11};
//       int sum= sumOfAll(arr);
//        System.out.println(sum);
//        int max =maxEle(arr);
//        System.out.println(max);
//
//        int [] oddN= oddNum(arr);
//        for (int i = 0; i < oddN.length; i++) {
//            System.out.print(oddN[i]+" ,");
//        }
//

//        String name= "Piyush";
//      String fullName=(name.concat("  kumar"));
//        System.out.println("Before '"+fullName +" '");
//        System.out.println(fullName.trim());

//        int [] duplic=duplicates(arr);
//        for (int i = 0; i < duplic.length; i++) {
//            System.out.println(duplic[i]);
//        }

       printPattern();

//        int num=2;
//
//        int resultsq=squareOfNu(num);
//        System.out.println(resultsq);
//        int resfac= findFac(num);
//
//        System.out.println(resfac);
    }
}
