package dsa.maths;

public class factorial {
    static long ncr(int n,int r){
        long res=1;
        for (int i=0;i<r;i++){
            res=res*(n-i);
            res=res/(i+1);
        }
        return res;
    }

    static void main() {
        System.out.println(ncr(10,3));
    }
}
