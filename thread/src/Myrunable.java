import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Myrunable implements Runnable{
    static int a = 0;
    static Object obj = new Object();
    static Lock lock = new ReentrantLock();

    @Override
    public void run() {
        synchronized (obj) {
            for (int i = 0; i < 100; i++) {
                lock.lock();
                System.out.println(Thread.currentThread().getName() + "我是子线程");
                a++;
                try {
                    Thread.sleep(100);


                    System.out.println(a);
                }catch (InterruptedException e) {
                    e.printStackTrace();
                }finally {
                    lock.unlock();

                }
            }
        }
    }
}
