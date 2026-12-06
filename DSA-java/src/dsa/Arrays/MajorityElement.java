package dsa.Arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    static int maj1(int[] arr){
        int n=arr.length;
        for (int i=0;i<n;i++){
            int count=0;
            for (int j=0;j<n;j++){
                if(arr[i]==arr[j]) count++;
            }
            if(count>n/2) return arr[i];
        }
        return -1;
    }
    static int maj2(int[] arr){
        Map<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<arr.length;i++){
          map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for (int key :map.keySet()){
            if(map.get(key)>arr.length/2){
                return key;
            }
        }
        return -1;
    }
    static int maj3(int[] arr){
        int count=0;
        int ele=0;
        for(int num :arr){
            if(count==0) ele=num;
            if (num==ele)                                    //Boyer–Moore Voting Algorithm
                count++;
            else count--;

        }
        return ele;
    }

    static void main() {
        int[] array={1,1,1,2,2,2,2,2,2,2,2,3,1,1,1};
        System.out.println(maj3(array));
    }
}
