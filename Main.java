public class Main {
    public static void main(String[] args) {

        LoyaltyService loyaltyService = new LoyaltyService();
        Customer customer = new Customer("CUST-101");

        Order order1 = new Order("ORD-1", 12000);
        Order order2 = new Order("ORD-2", 18000);

        loyaltyService.processOrder(customer, order1);
        loyaltyService.processOrder(customer, order2);

        System.out.println("Wallet Balance: " + customer.getWallet().getBalance());
        System.out.println("Current Tier: " + customer.getTier());

        loyaltyService.redeem(customer, 2000);

        System.out.println("Wallet Balance After Redemption: " +
                customer.getWallet().getBalance());
        System.out.println("Final Tier: " + customer.getTier());
    }
}
