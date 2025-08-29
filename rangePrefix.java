import java.util.Scanner;

public class rangePrefix {


    static void printArray(int[] arr){
        int n=arr.length;
        for(int i=0 ; i<n;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
//    static int[] makeprefixsumArray(int[]arr){
//        int n = arr.length;
//        int[] pref=new int[n];
//        pref[0]=arr[0];
//        for(int i=1 ; i< n; i++){
//            pref[i]=pref[i-1]+arr[i];
//        }
//        return pref;
//    }

    static int[] makeprefixsumArray(int[] arr){
        int n = arr.length;


        for(int i=1 ; i< n; i++){
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int n=sc.nextInt();
        int[] arr=new int[n+1];

        System.out.println("Enter"+n+"Element");
        for(int i=1;i<=n ;i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Input Array");
        printArray(arr);
        System.out.println("prefix sum array");
        int[] pref=makeprefixsumArray(arr);

        System.out.println("Enter number query ");
        int q = sc.nextInt();

        while(q-- >0){
            System.out.println("enter range");

            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = pref[r]-pref[l-1];

            System.out.println("sum "+ans);
        }
//        printArray(pref);
    }

}
