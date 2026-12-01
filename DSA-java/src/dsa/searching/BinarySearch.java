package dsa.searching;

public class BinarySearch {
    int search(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        while (high>=low){
            int mid=(low+high)/2;
            if(arr[mid]==target) return mid;
            else if (target>arr[mid]) {
                low=mid+1;
            }
            else high=mid-1;
        }
        return -1;
    }
    int RecursiveBinary(int[] arr,int low,int high,int target){
        if(low>high){
            return -1;
        }
        int mid=(low+high)/2;
        if(arr[mid]==target) return mid;
        else if (target>arr[mid]) return RecursiveBinary(arr,mid+1,high,target);
        else return RecursiveBinary(arr,low,mid-1,target);
//
    }


    static void main() {
        BinarySearch b=new BinarySearch();
        int[] arr={1,2,3,4,5,6,7,8,500};
        System.out.println(b.RecursiveBinary(arr,0,arr.length-1,5000));
    }
}
