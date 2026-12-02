import package kitchen.model;
class DaySales{
	private int billCount;
	private int total;

	public synchronized int issueBill(int amount) {
		billCount++;
		total = total + amount;
		return billCount;
	}

	public synchronized int getBillCount() {
		return billCount;
	}

	public synchronized int getTotal() {
		return total;
	}
}
