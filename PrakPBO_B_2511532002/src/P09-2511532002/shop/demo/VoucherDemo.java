package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {
    public static void main(String[] args) {
        //Voucher sah
        Voucher voucher1 = new Voucher.Builder("Hemat-10", 10)
                .minimumPurchase(100_000)
                .description("Diskon spesial")
                .build();
                System.out.println("Berhasil: "+voucher1.getCode()+" "+voucher1.getPercent()+"%), min" +voucher1.getMinimumPurchase());
        //voucher tidak sah (persentase diskon > 50)
        try{
            Voucher tidakSah = new Voucher.Builder("Diskon-80", 80).build();
            System.out.println("Berhasil (seharusnya ditolak.): "+tidakSah.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Gagal membuat voucher: "+e.getMessage());
        }
    }
}