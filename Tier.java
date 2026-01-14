enum Tier {
    SILVER(0, 1.0),
    GOLD(5000, 1.25),
    PLATINUM(20000, 1.5);

    private final int minPoints;
    private final double multiplier;

    Tier(int minPoints, double multiplier) {
        this.minPoints = minPoints;
        this.multiplier = multiplier;
    }

    public int getMinPoints() {
        return minPoints;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public static Tier fromPoints(int points) {
        if (points >= PLATINUM.minPoints) return PLATINUM;
        if (points >= GOLD.minPoints) return GOLD;
        return SILVER;
    }
}
