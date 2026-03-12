
public class Main {
    public static void main(String[] args) {
        /**
     * Uygulama yürütme sınıfı. HyperLogLog yapısının bireysel ve
     * birleşik küme kestirim performansını simüle eder.
     */
        // İdeal hassasiyet parametresi (p=12, m=4096)
        int precision = 12;
        HyperLogLog hll1 = new HyperLogLog(precision);
        HyperLogLog hll2 = new HyperLogLog(precision);

        // Veri Seti A: 50,000 benzersiz öğe eklenmesi
        for (int i = 0; i < 50000; i++) hll1.add("item_A_" + i);

        // Veri Seti B: 50,000 benzersiz öğe eklenmesi
        for (int i = 0; i < 50000; i++) hll2.add("item_B_" + i);

        // Bireysel kestirim sonuçlarının raporlanması
        System.out.println("HLL-1 Tahmini (Set A): " + hll1.estimate());
        System.out.println("HLL-2 Tahmini (Set B): " + hll2.estimate());

        // Merge (Birleştirme) operasyonu ile toplam küme büyüklüğünün hesaplanması
        hll1.merge(hll2);
        System.out.println("\n--- Birleştirme (Union) Sonrası ---");
        System.out.println("Birleşmiş Tahmin (A U B): " + hll1.estimate());
        System.out.println("Gerçek Toplam Değer: 100,000");
    }
}