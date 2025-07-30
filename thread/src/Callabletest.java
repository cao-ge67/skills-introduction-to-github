import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Callabletest
{
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Mycallable mycallable = new Mycallable();
        FutureTask<String> futureTask = new FutureTask<>(mycallable);
        new Thread(futureTask).start();
        String s=futureTask.get();
        System.out.println(s);

}}