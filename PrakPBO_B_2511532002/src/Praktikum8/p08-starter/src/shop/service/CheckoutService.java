package shop.service;

import shop.discount.DiscountStrategy;
import shop.exception.PaymentFailedException;
import shop.model.Order;
import shop.payment.PaymentMethod;

/**
 * Memproses satu pesanan dari awal sampai selesai.
 * Program ini BERJALAN BENAR, tetapi sulit diubah. Tugas Anda: membenahinya.
 */
public class CheckoutService {
    private final OrderCalculator calculator;
    private final InvoicePrinter printer;
    private final Notifier notifier;

    public CheckoutService(OrderCalculator calculator, InvoicePrinter printer, Notifier notifier) {
        this.calculator = calculator;
        this.printer = printer;
        this.notifier = notifier;
    }

    public long checkout(Order order, DiscountStrategy discount, PaymentMethod payment)
            throws PaymentFailedException {
        Bill bill = calculator.calculate(order, discount);
        payment.pay(bill.total());
        printer.print(order, bill, payment.name());
        notifier.notifyPaid(order, bill.total());
        return bill.total();
    }
}

    /* sebelum
    public long checkout(Order order, String memberLevel, String payCode, long funds)
            throws PaymentFailedException {
        Bill bill = calculator.calculate(order, memberLevel);
        PaymentMethod payment = switch (payCode) { // L3
            case "EWALLET" -> new EWalletPayment(funds);
            case "CARD" -> new CreditCardPayment(funds);
            default -> throw new IllegalArgumentException("Metode bayar tidak dikenal: " + payCode);
        };
        payment.pay(bill.total());
        printer.print(order, bill, payment.name());
        notifier.notifyPaid(order, bill.total());
        return bill.total();
    }
}
    */
/*
 * --- sebelum ---
 * // [R1] Menghitung sub total (shop.service.OrderCalculator)
 * long subtotal = 0;
 * for (Order.Line line : order.lines()) {
 * subtotal += line.total();
 * }
 * 
 * // [R2] Menghitung diskon (shop.service.OrderCalculator)
 * long discount = 0;
 * if (memberLevel.equals("GOLD")) {
 * discount = subtotal * goldPercent / 100;
 * }
 * 
 * // [R3] Menghitung berat barang dan biaya ongkir
 * (shop.service.OrderCalculator)
 * int grams = 0;
 * for (Order.Line line : order.lines()) {
 * grams += line.product().getWeightGram() * line.qty();
 * }
 * long shipping = grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;
 * long total = subtotal - discount + shipping;
 * 
 * //[R4] Metode pembayaran (Memilih metode)
 * PaymentMethod payment = switch (payCode) {
 * case "EWALLET" -> new EWalletPayment(funds);
 * case "CARD" -> new CreditCardPayment(funds);
 * default -> throw new IllegalArgumentException("Metode bayar tidak dikenal: "
 * + payCode);
 * };
 * // [R5] Pembayaran
 * payment.pay(total);
 * 
 * // [R6] Mencetak invoice (shop.service.InvoicePrinter)
 * System.out.println("--- INVOICE " + order.getOrderId() + " ---");
 * System.out.println("Kirim ke : " + order.getAddress().getRecipient()
 * + ", " + order.getAddress().getCity());
 * for (Order.Line line : order.lines()) {
 * System.out.println(line.product().getName() + " x" + line.qty()
 * + " = " + Rupiah.format(line.total()));
 * }
 * System.out.println("Subtotal : " + Rupiah.format(subtotal));
 * System.out.println("Diskon   : " + Rupiah.format(discount));
 * System.out.println("Ongkir   : " + Rupiah.format(shipping));
 * System.out.println("Total    : " + Rupiah.format(total));
 * System.out.println("Bayar    : " + payment.name());
 * 
 * // [R7] Mencetak SMS (shop.service.Notifier)
 * System.out.println("[SMS] " + order.getAddress().getRecipient() +
 * ": pesanan "
 * + order.getOrderId() + " sudah dibayar (" + Rupiah.format(total) + ")");
 * 
 * return total;
 * }
 */
