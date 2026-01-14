class LoyaltyService {

    // Rule: 1 point per ₹10 spent
    private static final int BASE_RATE = 10;

    public void processOrder(Customer customer, Order order) {
        int basePoints = (int) (order.getOrderAmount() / BASE_RATE);
        int finalPoints = (int) (basePoints * customer.getTier().getMultiplier());

        customer.getWallet().addPoints(finalPoints);
        customer.evaluateTier();

        System.out.println("Order processed. Points credited: " + finalPoints);
    }

    public void redeem(Customer customer, int points) {
        customer.getWallet().redeemPoints(points);
        customer.evaluateTier();

        System.out.println("Redeemed " + points + " points");
    }
}
