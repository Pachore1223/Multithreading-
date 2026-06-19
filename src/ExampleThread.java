

class Mythread extends Thread{

    @Override
    public void run() {
        for(int i=0;i<5;i++) {
            System.out.println("child Thread");
        }
    }
}
public class ExampleThread {
    //multitheading mean exceution multiple thread simultaneously to achieve concurrent excution.
    // Thread is independent  part of the progra..
    public static void main(String[] args) {
        Mythread mythread = new Mythread();
        mythread.start();
        for (int i = 0; i < 5; i++) {
            System.out.println("main");

        }

    }
}
