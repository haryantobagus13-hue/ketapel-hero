# Ketapel Hero

Game ketapel 2D berbasis HTML5 yang dibungkus sebagai aplikasi Android.

## Fitur saat ini
- 1.000 level yang dibuat secara prosedural dengan rentang kesulitan bertahap.
- Mekanik tarik-lepas ketapel, target, balok yang dapat dihancurkan, skor, jumlah tembakan, dan progres level.
- Progres permainan disimpan secara lokal di perangkat.
- Integrasi Google AdMob menggunakan ID TEST resmi Google: banner dan interstitial setiap 3 level selesai.
- Konfigurasi permintaan iklan ramah anak: child-directed treatment dan rating konten maksimum G.

Catatan: level dibuat secara prosedural, bukan 1.000 level yang dirancang satu per satu. Keseimbangan tingkat kesulitan dan performa masih perlu diuji pada perangkat nyata.

## Build APK debug
GitHub Actions akan membangun APK ketika source Android atau README berubah pada branch `main`. Build juga dapat dijalankan manual dari tab **Actions** dengan workflow **Build Ketapel Hero APK**.

Jika berhasil, unduh artifact bernama `ketapel-hero-debug-apk` dari halaman run GitHub Actions. File di dalamnya adalah `app-debug.apk`.

## Iklan
Semua ID iklan saat ini adalah ID TEST Google. Jangan menggantinya dengan ID iklan produksi sebelum konfigurasi akun AdMob, kepatuhan kebijakan iklan untuk audiens anak, dan pengujian aplikasi selesai. Jangan pernah mengklik iklan saat pengujian.

## Status
Source Android dan game sudah berada di repository. APK masih perlu dibangun dan diuji di perangkat fisik sebelum dianggap siap rilis.
