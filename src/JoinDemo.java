
class Joindemo1 extends Thread{
    @Override
    public void run() {
         for (int  i=0;i<5;i++){
             System.out.println("child Thread");
             try {
                 Thread.sleep(1000);
             } catch (InterruptedException e) {
                 System.out.println("interupted exception");
             }

         }
    }
}
public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Joindemo1 t1=new Joindemo1();
        t1.start();
        t1.join();// jo line excute kregaa whi wait kregaa

        for (int  i=0;i<3;i++){
            System.out.println("main Thread");

        }

    }
}
