class Cashier {
    private int n;
    private int discount;
    private int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new int[201];
        for (int i = 0; i < products.length; i++) {
            this.priceMap[products[i]] = prices[i];
        }
        this.customerCount = 0;
    }

    public double getBill(int[] product, int[] amount) {
        this.customerCount++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) this.priceMap[product[i]] * amount[i];
        }
        if (this.customerCount % this.n == 0) {
            bill *= (100.0 - this.discount) / 100.0;
        }
        return bill;
    }
}