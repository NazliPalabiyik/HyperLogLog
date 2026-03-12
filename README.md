# HyperLogLog — Olasılıksal Küme Büyüklüğü Tahmini

> Büyük veri kümelerindeki benzersiz eleman sayısını sabit bellek kullanarak tahmin eden olasılıksal bir veri yapısı.

---

## Proje Yapısı

```
├── HyperLogLog.java      # Çekirdek HLL veri yapısı (add, estimate, merge)
├── HLLConstants.java     # Alpha_m bias düzeltme katsayısı
├── HashUtils.java        # MurmurHash3 tabanlı 64-bit hash fonksiyonu
└── Main.java             # Demo uygulaması
```

---

## Nasıl Çalışır?

Her eleman hash'lenerek `m = 2^p` adet register'dan birine atanır. O register'da gözlemlenen en uzun sıfır dizisi uzunluğu (ρ) saklanır. Tahmin, tüm register'ların harmonik ortalamasından hesaplanır.

```
E = α_m * m² * (Σ 2^(-M[j]))⁻¹
```

### Düzeltme Mekanizmaları

| Durum | Yöntem |
|-------|--------|
| Küçük kardinalite (`E ≤ 2.5m`) | Linear Counting: `m * ln(m/V)` |
| Normal aralık | Ham tahmin |
| Büyük kardinalite | 32-bit overflow düzeltmesi |

---

## Hassasiyet & Bellek

Standart hata: `σ ≈ 1.04 / √m`

| p  | m     | Bellek | Hata  |
|----|-------|--------|-------|
| 10 | 1024  | 1 KB   | ~3.3% |
| **12** | **4096** | **4 KB** | **~1.6%** ← kullanılan |
| 14 | 16384 | 16 KB  | ~0.8% |

---

## Kurulum

```bash
javac HLLConstants.java HashUtils.java HyperLogLog.java Main.java
java Main
```

---

## Örnek Çıktı

><img width="685" height="214" alt="Ekran görüntüsü 2026-03-12 215920" src="https://github.com/user-attachments/assets/eb95465d-97a1-407a-9002-20124ee5d5aa" />



