public class BankStatementBatchProcessor {

    private int processedCount = 0;

    // FIX: Synchronize counter updates to prevent race conditions
    // when multiple threads increment the shared counter concurrently.

    private synchronized void incrementCount() {
        processedCount++;
    }

    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                incrementCount();
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        return processedCount;
    }
}

//FIX : The processedCount variable was being updated concurrently by multiple threads,
// causing lost increments due to a race condition. The counter update was moved
// into a synchronized method to ensure thread-safe and accurate counting.