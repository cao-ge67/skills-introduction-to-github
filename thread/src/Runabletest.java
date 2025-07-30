public class Runabletest {
    public static void main(String[] args) {
        Myrunable myrunable = new Myrunable();
        Thread thread = new Thread(myrunable);
        thread.setName("线程1");
        thread.start();

        Thread thread2 = new Thread(myrunable);
        thread2.setName("线程2");
        thread2.start();
    }
}
