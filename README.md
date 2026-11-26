# YKS Takip

Tablette çalışan kişisel YKS takip uygulaması (Sayısal, Eşit Ağırlık, Sözel, Dil).

## Özellikler
- **Giriş ekranı:** İlk açılışta isim, alan, hedef üniversite/bölüm ve hedef puan
- **Hedefim:** Son denemelerden tahmini puan ve hedefe kalan puan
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
