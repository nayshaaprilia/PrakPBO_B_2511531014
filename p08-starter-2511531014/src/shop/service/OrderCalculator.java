package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.model.Shippable;

/** Menghitung subtotal, diskon, ongkir, dan total satu pesanan. */
public class OrderCalculator {
    private final long ratePerKg;

    public OrderCalculator(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        // R1 hitung subtotal dan berat barang yang bisa dikirim
        long subtotal = 0;
        int grams = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
            if (line.product() instanceof Shippable item) {
                grams += item.getWeightGram() * line.qty();
            }
        }

        // R2 hitung diskon
        long discount = discountStrategy.discountFor(subtotal);

        // R3 hitung ongkir
        long shipping = grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;

        // R5 hitung total
        long total = subtotal - discount + shipping;

        return new Bill(subtotal, discount, shipping, total);
    }
}