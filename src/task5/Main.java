
package task5;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class Main {

    public static void main(String[] args)
            throws InterruptedException, ExecutionException {

        List<Callable<TestResult>> tests = List.of(
                fakeTest("LoginTest", 350, Status.PASSED),
                fakeTest("CreateTaskTest", 420, Status.PASSED),
                fakeTest("UpdateTaskTest", 480, Status.FAILED),
                fakeTest("DeleteTaskTest", 300, Status.PASSED),
                fakeTest("CommentTest", 390, Status.PASSED),
                fakeTest("SearchTest", 450, Status.PASSED),
                fakeTest("StatsTest", 500, Status.FAILED),
                fakeTest("LogoutTest", 310, Status.PASSED)
        );

        ParallelRunner runner = new ParallelRunner();
        runner.runTests(tests);

        System.out.println();

        DataAggregator aggregator = new DataAggregator();
        ProductInfo product = aggregator.aggregateProductInfo("Ноутбук");

        System.out.println(product);

        System.out.println();
        System.out.println("=== Блокирующая очередь ===");

        demonstrateQueue();
    }

    private static Callable<TestResult> fakeTest(
            String name, long durationMs, Status status) {

        return () -> {
            Thread.sleep(durationMs);
            return new TestResult(name, status, durationMs);
        };
    }

    private static void demonstrateQueue() throws InterruptedException {
        SimpleBlockingQueue<Integer> queue = new SimpleBlockingQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    queue.enqueue(i);
                    System.out.println("Добавлено: " + i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    int item = queue.dequeue();
                    System.out.println("Извлечено: " + item);
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}
