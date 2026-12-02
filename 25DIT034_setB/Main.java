import package kitchen.app;
class Main{
    public static void main(String[] args) {
        DaySales daySales = new DaySales();
        Counter[] counters = {
                new DineInCounter(new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, daySales),
                new OnlineCounter(new String[]{"Soup", "Pasta", "Burger", "Pizza"}, daySales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        int totalRejected = 0;
        for (Counter counter : counters) {
            System.out.println(counter);
            totalRejected += counter.getRejected();
        }
        System.out.println("Total bills: " + daySales.getTotalBills());
        System.out.println("Total rejected: " + totalRejected);
        System.out.println("Day total: " + daySales.getDayTotal());
    }
}