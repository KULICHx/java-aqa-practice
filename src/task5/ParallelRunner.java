package task5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ParallelRunner {

    public void runTests(List<Callable<TestResult>> tests)
            throws InterruptedException, ExecutionException {

        List<TestResult> results = new ArrayList<>(tests.size());
        long startTime = System.nanoTime();

        try (ExecutorService executor = Executors.newFixedThreadPool(4)) {
            List<Future<TestResult>> futures = executor.invokeAll(tests);

            for (Future<TestResult> future : futures) {
                results.add(future.get());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }

        long elapsedTimeMs = TimeUnit.NANOSECONDS.toMillis(
                System.nanoTime() - startTime
        );

        int passed = 0;
        int failed = 0;
        long totalDurationMs = 0;

        for (TestResult result : results) {
            totalDurationMs += result.durationMs();

            if (result.status() == Status.PASSED) {
                passed++;
            } else if (result.status() == Status.FAILED) {
                failed++;
            }
        }

        printReport(passed, failed, totalDurationMs, elapsedTimeMs);
    }

    private void printReport(int passed, int failed,
                             long totalDurationMs, long elapsedTimeMs) {

        System.out.println("Прошло: " + passed + ", упало: " + failed);
        System.out.println("Суммарное время тестов: " + totalDurationMs + " ms");
        System.out.println("Реальное время прогона: " + elapsedTimeMs + " ms");
        System.out.println("Параллельность сэкономила: "
                + (totalDurationMs - elapsedTimeMs) + " ms");
    }
}
