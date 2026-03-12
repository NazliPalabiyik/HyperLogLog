public class HashUtils {
    /**
     * MurmurHash3 algoritmasının finalizer bileşenini kullanarak
     * düşük çarpışma oranlı 64-bitlik bir hash değeri üretir.
     */
    public static long hash(Object o) {
        if (o == null) return 0;
        String s = o.toString();
        long h = 1125899906842597L; // Başlangıç seed değeri

        for (int i = 0; i < s.length(); i++) {
            h = 31 * h + s.charAt(i);
        }

        // Avalanche effect (çığ etkisi) oluşturarak bitlerin
        // homojen dağılımını sağlayan karıştırma işlemleri.
        h ^= (h >>> 33);
        h *= 0xff51afd7ed558ccdL;
        h ^= (h >>> 33);
        h *= 0xc4ceb9fe1a85ec53L;
        h ^= (h >>> 33);
        return h;
    }
}