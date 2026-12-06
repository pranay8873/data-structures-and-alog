package dsa.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Alteranate {
    static int[] alter(int[] arr){
        int n=arr.length;
        List<Integer> pos=new ArrayList<>();
        List<Integer> neg=new ArrayList<>();
        for (int i=0;i<n;i++){
            if(arr[i]>0) pos.add(arr[i]);
            else neg.add(arr[i]);
        }
        for (int i=0;i<n/2;i++){
            arr[i*2]=pos.get(i);
            arr[i*2+1]= neg.get(i);
        }
        return arr;

    }
    static int[] alter2(int[] arr){
        int n=arr.length;
        int[] ans=new int[n];
        int pos=0;
        int neg=1;
        for (int i=0;i<n;i++){
            if(arr[i]>0){
                ans[pos]=arr[i];
                pos+=2;
            }else {
                ans[neg]=arr[i];
                neg+=2;
            }
        }
        return ans;
    }
    static int[] alter3(int[] arr){
        int n=arr.length;
        List<Integer> pos=new ArrayList<>();
        List<Integer> neg=new ArrayList<>();
        for (int i=0;i<n;i++){
            if(arr[i]>0) pos.add(arr[i]);
            else neg.add(arr[i]);
        }

        if(pos.size()>neg.size()) {

            for (int i = 0; i <neg.size(); i++) {
                arr[i * 2] = pos.get(i);
                arr[i * 2 + 1] = neg.get(i);
            }
            int index=neg.size()*2;
            for (int i=index;i<pos.size();i++){
                arr[i]=pos.get(i);
                index++;
            }
        }else{

            for (int i = 0; i <pos.size(); i++) {
                arr[i * 2] = pos.get(i);
                arr[i * 2 + 1] = neg.get(i);
            }
            int index=pos.size()*2;
            for (int i=index;i<neg.size();i++){
                arr[i]=neg.get(i);
                index++;
            }
        }

        return arr;

    }

    static void main() {
        int[] arr={1,2,3,-3,-1,-6,4,-8};
        int[] arr2={1,2,3,-1,-2,-2,-1,-3,-2};
        System.out.println(Arrays.toString(alter2(arr)));
        System.out.println(Arrays.toString(alter3(arr2)));
    }
}
