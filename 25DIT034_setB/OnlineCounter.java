
import package kitchen.model;

class OnlineCounter extends Counter {
    OnlineCounter(String[] items, DaySales daySales) {
        super("Online", items, daySales);
    }

    @Override
    int extraCharge() {
        return 40;
    }
}