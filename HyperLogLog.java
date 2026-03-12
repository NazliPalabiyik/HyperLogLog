public class HyperLogLog {
    private final int p;             // Logaritmik hassasiyet parametresi
    private final int m;             // Toplam register (kova) sayısı
    private final double alphaMM;    // Bias düzeltme sabiti
    private final byte[] registers;  // Her kova için gözlemlenen maksimum rho değeri

    public HyperLogLog(int p) {
        if (p < 4 || p > 16) {
            throw new IllegalArgumentException("Hassasiyet parametresi [4, 16] aralığında olmalıdır.");
        }
        this.p = p;
        this.m = 1 << p;
        this.registers = new byte[m];
        this.alphaMM = HLLConstants.calculateAlphaMM(p, m);
    }

    /**
     * Girdiyi hashleyerek ilgili register indeksine atar ve
     * gözlemlenen en uzun sıfır dizisi uzunluğunu (rho) günceller.
     */
    public void add(Object o) {
        long x = HashUtils.hash(o);

        // İlk p bit, verinin hangi kovaya (register) ait olduğunu belirler.
        int index = (int) (x >>> (64 - p));

        // Kalan bitlerdeki en soldaki 1'in pozisyonu (rho) hesaplanır.
        // Bu değer, kümedeki benzersiz eleman sayısının olasılıksal göstergesidir.
        long w = (x << p) | (1L << (p - 1));
        int rho = Long.numberOfLeadingZeros(w) + 1;

        // Yalnızca daha düşük olasılıklı (daha büyük rho) olaylar kaydedilir.
        if (rho > registers[index]) {
            registers[index] = (byte) rho;
        }
    }

    /**
     * Harmonik ortalama kullanarak küme büyüklüğünü (cardinality) tahmin eder.
     */
    public long estimate() {
        double sum = 0;
        for (byte r : registers) {
            sum += Math.pow(2, -r);
        }

        // Ham kestirim değeri (Raw Estimate)
        double estimate = alphaMM * (1.0 / sum);

        // Küçük veri setleri için doğrusal sayım (Linear Counting) düzeltmesi.
        if (estimate <= 2.5 * m) {
            int V = 0;
            for (byte r : registers) if (r == 0) V++;
            if (V > 0) {
                estimate = m * Math.log((double) m / V);
            }
        }
        // Büyük veri setleri için 32-bit sınır aşımı düzeltmesi.
        else if (estimate > (1.0 / 30.0) * Math.pow(2, 32)) {
            estimate = -Math.pow(2, 32) * Math.log(1.0 - (estimate / Math.pow(2, 32)));
        }

        return Math.round(estimate);
    }

    /**
     * İki farklı HLL yapısını kayıpsız bir şekilde birleştirir (Commutative/Associative).
     */
    public void merge(HyperLogLog other) {
        for (int i = 0; i < m; i++) {
            this.registers[i] = (byte) Math.max(this.registers[i], other.registers[i]);
        }
    }
}