import java.util.concurrent.Callable;

public  class Mycallable implements Callable<String> {
    @Override
    public synchronized String call() throws Exception {
        return "我是子线程";

    }


}
