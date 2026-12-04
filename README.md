<p align="center">
  <img src="assets/logo.png" alt="SH TV BOX Logo" width="180" />
</p>

<h1 align="center">SH TV BOX</h1>

<p align="center">
  <strong>Android TV & Mobil Medya, Canlı TV, Dizi ve Film Oynatıcı Uygulaması</strong>
</p>

---

## Proje Hakkında

**SH TV BOX**, Android TV (`Leanback Launcher`) ve Android mobil cihazlar için yapılandırılmış medya oynatıcı (IPTV / VOD) projesidir. Canlı TV, dizi, film ekranları ve AndroidX Media3 ExoPlayer tabanlı dahili oynatıcı yapısını içerir.

### Öne Çıkan Özellikler
- **Android TV & Kumanda Desteği:** `LEANBACK_LAUNCHER` ve D-Pad navigasyon uyumluluğu.
- **Media3 ExoPlayer Entegrasyonu:** HLS (`.m3u8`), DASH (`.mpd`) ve akış oynatma desteği.
- **Kategori & İçerik Ekranları:** `SplashActivity`, `MainActivity`, `TVActivity`, `DiziActivity`, `DiziDetayActivity`, `FilmDetayActivity` ve `WebActivity`.
- **Otomatik GitHub Actions Derlemesi:** `.github/workflows/main.yml` ile Debug APK üretimi, Artifact ve Release yayını.

---

## Klasör Yapısı

```text
SH-TV-BOX/
├── .github/
│   └── workflows/
│       └── main.yml              # GitHub Actions otomatik APK derleme ve Release iş akışı
├── app/
│   ├── build.gradle              # AGP 8.7.3, Media3 1.4.1 ve AndroidX bağımlılıkları
│   └── src/main/
│       ├── AndroidManifest.xml   # İzinler, FileProvider ve TV/Mobil aktivite tanımları
│       ├── java/com/sh/tvbox/    # Java kaynak kodları ve BaseUrl yapılandırması
│       └── res/
│           ├── drawable/         # tv_banner.png
│           ├── layout/           # activity_splash.xml, activity_main.xml, activity_player.xml
│           ├── mipmap-xxxhdpi/   # ic_launcher.png, ic_launcher_round.png
│           ├── values/           # colors.xml, strings.xml, themes.xml
│           └── xml/              # file_paths.xml
├── assets/
│   └── logo.png                  # SH TV BOX logosu (512x512)
├── original_apk_files/           # Referans orijinal APK dosyaları
├── build.gradle                  # Kök Gradle dosyası
├── gradle.properties             # Gradle ve AndroidX ayarları
├── settings.gradle               # Proje modül ayarları
└── .gitignore                    # Git hariç tutulan dosyalar
```

---

## Yayın URL Tanımlama

`app/src/main/java/com/sh/tvbox/util/BaseUrl.java` dosyasındaki `API_BASE_URL` değerini veya `PlayerActivity` çağrılarındaki `stream_url` parametresini kendi yayın/API kaynağınıza göre güncelleyebilirsiniz.
