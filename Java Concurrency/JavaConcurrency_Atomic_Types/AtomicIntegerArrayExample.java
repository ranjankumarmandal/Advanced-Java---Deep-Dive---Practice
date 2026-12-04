import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.LockSupport;

public class AtomicIntegerArrayExample {

    public static void main(String[] args) throws InterruptedException {
        basicOperations();
        System.out.println("\n--- Get and Set ---");
        getAndSet();
        System.out.println("\n--- Compare and Set ---");
        compareAndSet();
        System.out.println("\n--- Increment Decrement ---");
        incrementDecrement();
        System.out.println("\n--- Add Delta ---");
        addDelta();
        System.out.println("\n--- Functional Update ---");
        functionalUpdate();
        System.out.println("\n--- Lazy Set ---");
        lazySet();
        System.out.println("\n--- Per Index Counter ---");
        perIndexCounter();
        System.out.println("\n--- Statistics Collection ---");
        statisticsCollection();
        System.out.println("\n--- Concurrent Access ---");
        concurrentAccess();
        System.out.println("\n--- Backoff Update ---");
        backoffUpdate();
        System.out.println("\n--- Partitioned Counter ---");
        partitionedCounter();
    }

    private static void basicOperations() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);

        array.set(0, 10);
        array.set(1, 20);
        array.set(2, 30);

        System.out.println("Index 0: " + array.get(0));
        System.out.println("Index 1: " + array.get(1));
        System.out.println("Index 2: " + array.get(2));
        System.out.println("Array length: " + array.length());
    }

    private static void getAndSet() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        int oldValue = array.getAndSet(0, 20);
        System.out.println("getAndSet(0, 20) returned: " + oldValue);
        System.out.println("Index 0: " + array.get(0));

        oldValue = array.getAndSet(1, 30);
        System.out.println("getAndSet(1, 30) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));
    }

    private static void compareAndSet() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        boolean result = array.compareAndSet(0, 10, 20);
        System.out.println("compareAndSet(0, 10, 20): " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, 10, 30);
        System.out.println("compareAndSet(0, 10, 30) again: " + result);
        System.out.println("Index 0: " + array.get(0));

        result = array.compareAndSet(0, 20, 30);
        System.out.println("compareAndSet(0, 20, 30): " + result);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void incrementDecrement() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        int newValue = array.incrementAndGet(0);
        System.out.println("incrementAndGet(0) returned: " + newValue);
        System.out.println("Index 0: " + array.get(0));

        int oldValue = array.getAndIncrement(1);
        System.out.println("getAndIncrement(1) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));

        newValue = array.decrementAndGet(0);
        System.out.println("decrementAndGet(0) returned: " + newValue);
        System.out.println("Index 0: " + array.get(0));

        oldValue = array.getAndDecrement(1);
        System.out.println("getAndDecrement(1) returned: " + oldValue);
        System.out.println("Index 1: " + array.get(1));
    }

    private static void addDelta() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        int result = array.addAndGet(0, 5);
        System.out.println("addAndGet(0, 5) returned: " + result);
        System.out.println("Index 0: " + array.get(0));

        int oldResult = array.getAndAdd(0, 10);
        System.out.println("getAndAdd(0, 10) returned: " + oldResult);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void functionalUpdate() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        int result = array.updateAndGet(0, x -> x * 2);
        System.out.println("updateAndGet(0, x*2) returned: " + result);
        System.out.println("Index 0: " + array.get(0));

        int oldResult = array.getAndUpdate(0, x -> x + 5);
        System.out.println("getAndUpdate(0, x+5) returned: " + oldResult);
        System.out.println("Index 0: " + array.get(0));
    }

    private static void lazySet() {
        AtomicIntegerArray array = new AtomicIntegerArray(5);
        array.set(0, 10);

        array.lazySet(0, 20);
        System.out.println("After lazySet(0, 20): " + array.get(0));

        array.lazySet(1, 30);
        System.out.println("After lazySet(1, 30): " + array.get(1));
    }

    private static void perIndexCounter() {
        AtomicIntegerArray counters = new AtomicIntegerArray(10);

        counters.incrementAndGet(0);
        counters.incrementAndGet(1);
        counters.incrementAndGet(0);

        System.out.println("Counter 0: " + counters.get(0));
        System.out.println("Counter 1: " + counters.get(1));
        System.out.println("Counter 2: " + counters.get(2));
    }

    private static void statisticsCollection() {
        AtomicIntegerArray stats = new AtomicIntegerArray(5);

        stats.incrementAndGet(0);
        stats.incrementAndGet(2);
        stats.incrementAndGet(0);

        for (int i = 0; i < stats.length(); i++) {
            System.out.println("Event type " + i + ": " + stats.get(i));
        }
    }


}
