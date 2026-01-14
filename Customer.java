class Customer {
    private final String customerId;
    private Tier tier;
    private final PointsWallet wallet;

    public Customer(String customerId) {
        this.customerId = customerId;
        this.wallet = new PointsWallet();
        this.tier = Tier.SILVER;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Tier getTier() {
        return tier;
    }

    public PointsWallet getWallet() {
        return wallet;
    }

    public void evaluateTier() {
        this.tier = Tier.fromPoints(wallet.getBalance());
    }
}
