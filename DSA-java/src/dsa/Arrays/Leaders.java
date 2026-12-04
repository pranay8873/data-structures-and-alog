package dsa.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Leaders {
    static int[] lea1(int[] arr){
        int n=arr.length;
        List<Integer> answer=new ArrayList<>();
        for (int i=0;i<n;i++){
            boolean leader=true;
            for (int j=i+1;j<n;j++){
                if(arr[j]>arr[i]) leader=false;
            }
            if (leader) answer.add(arr[i]);
        }
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }

    static void main() {
        int[] arr={1,2,50,30,12,24,16,7,9};
        System.out.println(Arrays.toString(lea1(arr)));
    }
}
