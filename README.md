# YKS Takip

Tablette çalışan kişisel YKS takip uygulaması (Sayısal, Eşit Ağırlık, Sözel, Dil).

## Özellikler
- **Giriş ekranı:** İlk açılışta isim, alan, hedef üniversite/bölüm ve hedef puan
- **Hedefim:** ÖSYM 2026 verisinden üniversite/bölüm seçimi, hedef sıralama ve tahmini sıralama
- **Günün kelimesi:** İnternet varken TDK'dan çekilir, yoksa yedek listeden gösterilir
- **Denemeler:** TYT/AYT doğru-yanlış girişi, otomatik net hesabı, gelişim grafikleri
- **Konular:** TYT + seçilen alanın AYT/YDT konu listesi (Başlanmadı / Bitti / Tekrar lazım)
- **Çalışma:** Pomodoro ve kronometre, ders bazında süre istatistikleri
- **Puan Hesapla:** Netler ve diplomadan tahmini TYT / SAY puanı
- **Ayarlar:** Sınav tarihi, günlük hedef, pomodoro süreleri, yedekleme

## Kurulum
`YKS-Takip.apk` dosyasını tablete indirip yükleyin (Android 7+).

## Yapı
Arayüzün tamamı `app/src/main/assets/index.html` içinde (HTML/CSS/JS).
Android tarafı bu sayfayı açan basit bir WebView (`MainActivity.java`).
Veriler cihazda `localStorage` içinde tutulur.

## Derleme
Android SDK (platform 34, build-tools 34) ve Gradle 8.x gerekir:

```
echo "sdk.dir=/android-sdk/yolu" > local.properties
gradle assembleRelease
```
APK: `app/build/outputs/apk/release/app-release.apk`

## Veri kaynakları
- `app/src/main/assets/programlar.js`: ÖSYM, 2026 Yılı Lisans Programları En Küçük ve En Büyük Puanlar (TABLO-4)
- Sıralama tahmini: ÖSYM, 2026-YKS Yerleştirme Puanlarının Yığınsal Dağılımı (`index.html` içindeki `DAGILIM`)
