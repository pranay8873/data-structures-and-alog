package dsa.Arrays;

import java.util.Arrays;

public class Missing {
    static int missing(int[] arr){
        int n=arr.length;
        int start=0;
        for (int i=0;i<n;i++){
            boolean found=false;
            for (int num: arr){
                if(num==i){
                    found=true;
                    break;
                }
            }
            if(!found){
                return i;
            }

        }
        return -1;
    }
    static int missing2(int[] arr){
        Arrays.sort(arr);
        int n=arr.length;
        for (int i=0;i<n-1;i++){
            if(arr[i]!=i){
                return i;
            }
        }
        return n;
    }

    static void main() {
        int[] arr={0,1,2,3,4,5,6,7,8,9};
        System.out.println(missing2(arr));
    }
}
