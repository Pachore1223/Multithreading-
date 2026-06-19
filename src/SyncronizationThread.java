class Addition {
    int sum=0;
    public void add(){
        sum =sum+1;
    }
}
class MyThread1 extends Thread{
      Addition add;
      MyThread1(Addition add){
          this.add=add;

      }
    @Override
    public void run() {
        for(int i=0;i<1000;i++){
            add.add();
        }
    }
}

class MyThread2 extends Thread{
    Addition add;
    MyThread2(Addition add){
        this.add=add;

    }
    @Override
    public void run() {
        for(int i=0;i<1000;i++){
            add.add();
        }
    }
}


public class SyncronizationThread {
    public static void main(String[] args) throws InterruptedException {
            Addition addition=new Addition();
            MyThread1 t1=new MyThread1(addition);
            MyThread2 t2=new MyThread2(addition);
            t1.start();
            t2.start();


            t1.join();
            t1.join();
     System.out.println("final summ"+addition.sum);
    }
}
