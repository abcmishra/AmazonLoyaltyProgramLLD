class PointsWallet {
    private int balance;

    public synchronized void addPoints(int points) {
        balance += points;
    }

    public synchronized void redeemPoints(int points) {
        if (balance < points) {
            throw new IllegalArgumentException("Insufficient points");
        }
        balance -= points;
    }

    public synchronized int getBalance() {
        return balance;
    }
}
