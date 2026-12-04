package dsa.Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Dublicates {
    static int uniqueElements1(int[] arr){
        Set<Integer> ele=new HashSet<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            ele.add(arr[i]);
        }
        int i=0;
        for(int num:ele){
            arr[i]=num;
            i++;
        }
        return i;
    }
    static int uniqueElements2(int[] arr){
        if(arr.length==0) return 0;
        Arrays.sort(arr);
        int i=0;
        for(int j=i+1;j<arr.length;j++){
            if(arr[j]!=arr[i]){
                arr[i+1]=arr[j];
                i++;
            }
        }
        return i+1;
    }


    static void main() {
        int[] numbers={1,1,1,1,2,2,2,3,4,5,3,3,4};
        System.out.println(Dublicates.uniqueElements2(numbers));
        System.out.println(Arrays.toString(numbers));

    }
}
