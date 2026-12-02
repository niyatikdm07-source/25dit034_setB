import package kitchen.model;
class DineInCounter extends Counter {
    DineInCounter(String[] items, DaySales daySales) {
        super("Dine-in", items, daySales);
    }

    @Override
    int extraCharge() {
        return 20;
    }
}
