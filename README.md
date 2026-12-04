<p align="center">
  <img src="assets/logo.png" alt="SH TV BOX Logo" width="180" />
</p>

<h1 align="center">SH TV BOX</h1>

<p align="center">
  <strong>Android TV & Mobil Medya, Canlı TV, Dizi ve Film Oynatıcı Uygulaması</strong>
</p>

---

## 📋 Proje Hakkında

**SH TV BOX**, Android TV (`Leanback Launcher`) ve Android mobil cihazlar için tasarlanmış modern bir medya akış (IPTV / VOD) uygulamasıdır. Canlı TV kanalları, diziler, filmler ve ExoPlayer tabanlı dahili medya oynatıcı altyapısını destekler.

### ✨ Öne Çıkan Özellikler
- **Android TV & Kumanda Desteği:** `LEANBACK_LAUNCHER` ve D-Pad navigasyon uyumluluğu.
- **ExoPlayer Entegrasyonu:** HLS (`.m3u8`), DASH (`.mpd`), MP4 ve DRM destekli akıcı video oynatma.
- **Kategori & İçerik Yönetimi:** Canlı TV (`TVActivity`), Dizi (`DiziActivity`), Film (`FilmDetayActivity`) ve Web oynatıcı (`WebActivity`) modülleri.
- **Resim İçinde Resim (PiP):** `supportsPictureInPicture` desteği ile çoklu görev.
- **Otomatik Güncelleme & Bildirim:** Uygulama içi güncelleme kontrolü ve bildirim altyapısı.

---

## 🗂️ Klasör Yapısı

```text
SH-TV-BOX/
├── .github/
│   └── workflows/
│       └── android-ci.yml        # GitHub Actions otomatik APK derleme iş akışı
├── app/
│   ├── build.gradle              # Uygulama bağımlılıkları (ExoPlayer, Glide, Leanback)
│   └── src/main/
│       ├── AndroidManifest.xml   # Uygulama izinleri ve TV/Mobil aktivite tanımları
│       ├── java/com/sh/tvbox/    # Yeniden yapılandırılmış kaynak kod iskeleti
│       └── res/                  # Logo, TV Banner, renkler, temalar ve düzenler
├── assets/
│   └── logo.png                  # SH TV BOX resmi logosu (512x512)
├── original_apk_files/           # Orijinal derlenmiş APK bileşenleri (referans)
├── build.gradle                  # Kök Gradle yapılandırması
├── settings.gradle               # Proje modül ayarları
└── .gitignore                    # Git hariç tutulan dosyalar
```

---

## 🚀 Kurulum ve Derleme

1. Depoyu klonlayın:
   ```bash
   git clone https://github.com/kullanici-adiniz/SH-TV-BOX.git
   cd SH-TV-BOX
   ```
2. **Android Studio** ile projeyi açın veya terminal üzerinden derleyin:
   ```bash
   ./gradlew assembleDebug
   ```
3. Oluşan APK dosyasını `app/build/outputs/apk/debug/` dizininden alıp Android TV Box veya telefonunuza kurabilirsiniz.

---

## 📄 Lisans

Bu proje eğitim ve geliştirme amaçlı olarak GitHub standartlarına uygun şekilde yapılandırılmıştır.
