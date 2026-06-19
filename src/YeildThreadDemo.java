

class yeidThread extends Thread{

    @Override
    public void run() {
        for(int i=0;i<10;i++){
            System.out.println(Thread.currentThread().getName()+"----"+i);
            Thread.yield();
        }
    }
}


public class YeildThreadDemo {
    public static void main(String[] args) {


        yeidThread t1=new yeidThread();
        yeidThread t2=new yeidThread();
        t1.start();
        t2.start();




    }

}
