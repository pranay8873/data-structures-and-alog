package fundamentals.abstraction.threads;

public class Example2 implements Runnable{

    @Override
    public void run() {
        System.out.println("Executed from runnable");
    }
    int count=0;
    void count(){
        count++;
    }

    static void main() throws InterruptedException {
            Example2 eg=new Example2();
            Thread t1=new Thread(eg);
        System.out.println(t1.getState());

            t1.start();
            Thread t2=new Thread(()-> System.out.println("using lambda functions.."));
        System.out.println(t2.getState());
            t2.start();
        System.out.println(t1.getState());
        System.out.println(t2.getState());
        t1=new Thread(()->
        {
            for (int i=0;i<10;i++){
                System.out.println("A : "+i);
            }
        });
        t2=new Thread(()->{
            for (int i=0;i<10;i++){
                System.out.println("B : "+i);
            }
        });
        t1.start();
        t1.sleep(200000);
        System.out.println(t1.getState());
        t2.start();

    }
}
