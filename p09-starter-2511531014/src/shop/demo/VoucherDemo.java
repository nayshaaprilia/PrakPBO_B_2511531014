package shop.demo;

import shop.model.Voucher;
import shop.service.Rupiah;

/** Demo pembuatan Voucher sah dan tidak sah menggunakan Voucher.Builder. */
public class VoucherDemo {

    public static void main(String[] args) {
        Voucher sah = new Voucher.Builder("KOPI20", 20)
                .minimumPurchase(100_000)
                .description("Diskon 20% untuk pembelian minimal Rp100.000")
                .build();
        System.out.println("Voucher sah: " + sah.getCode()
                + " (" + sah.getPercent() + "%), min. "
                + Rupiah.format(sah.getMinimumPurchase())
                + " - " + sah.getDescription());

        try {
            new Voucher.Builder("SUPER80", 80).build();
            System.out.println("Voucher tidak sah: DITERIMA (seharusnya ditolak!)");
        } catch (IllegalStateException e) {
            System.out.println("Voucher tidak sah ditolak -> " + e.getMessage());
        }
    }
}
