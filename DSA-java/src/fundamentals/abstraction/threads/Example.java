package fundamentals.abstraction.threads;

public class Example  extends Thread{
    public void run(){
        System.out.println("Thread Executed...");
    }

    static void main() {
        Example ex=new Example();
        ex.start();
    }
}
