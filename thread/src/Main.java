public class Main {
    public static void main(String[] args) {
        Mythread mythread = new Mythread();
        Mythread mythread1 = new Mythread();
        mythread.setName("线程1");
        mythread1.setName("线程2");
        mythread.start();

        mythread1.setDaemon(true);
        mythread1.yield();
        try {
            mythread1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}