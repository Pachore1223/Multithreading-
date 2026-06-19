import javax.swing.plaf.TableHeaderUI;

class SleepThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(getName() + "---" + i);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
              System.out.println("intrupted Exception ");
            }
        }
    }

}
public class SleepDemo {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        SleepThread t1=new SleepThread();
        t1.start();
    }
}
