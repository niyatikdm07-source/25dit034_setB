import package kitchen.model;
abstract class Counter implements Runnable {
    private final String name;
    private final String[] items;
    private final DaySales daySales;
    private int bills;
    private int rejected;
    private int amount;

    Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

    abstract int extraCharge();

    @Override
    public void run() {
        for (String item)) {
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(50);
                int billNumber = daySales.issueBill(price);
                bills++;


                amount += price;
                System.out.printf("B%02d %s %s Rs. %d%n", billNumber, name, item, price);
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread();
                return;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}


