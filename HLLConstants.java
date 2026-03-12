public class HLLConstants {
    /**
     * Kova sayısına (m) bağlı olarak Flajolet ve ark. tarafından
     * tanımlanan teorik alpha_m düzeltme katsayısını hesaplar.
     */
    public static double calculateAlphaMM(int p, int m) {
        double alpha;
        if (m == 16) alpha = 0.673;
        else if (m == 32) alpha = 0.697;
        else if (m == 64) alpha = 0.709;
        else alpha = 0.7213 / (1 + 1.079 / m);

        // Formüldeki alpha_m * m^2 çarpımı sabit olduğundan önbelleğe alınır.
        return alpha * m * m;
    }
}