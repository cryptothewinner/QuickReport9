# QuickReport9

QuickReport9, Jetpack Compose + Hilt + Retrofit altyapısıyla geliştirilmiş, **n8n webhook** üzerinden yapay zeka destekli veri analizi yapan bir Android uygulamasıdır.  
Kullanıcı, uygulama üzerinden bir **prompt** (talimat/metin) girer ve "Gönder" butonuna tıkladığında bu veri n8n sunucusuna gönderilir.  
Gelen yanıt uygulama ekranında gösterilir.

---

## 🚀 Özellikler
- **Jetpack Compose** ile modern UI
- **Hilt (Dagger)** ile bağımlılık enjeksiyonu
- **Retrofit + OkHttp** ile HTTP istekleri
- n8n **Webhook** entegrasyonu
- API yanıtlarını ekranda gerçek zamanlı gösterme
- Basit, modüler ve genişletilebilir mimari

---

## 📱 Ekran Görüntüsü
![Uygulama Ekranı](docs/screenshot.png)

---

## 🛠 Teknoloji Yığını
- **Dil:** Kotlin 1.9.x
- **UI:** Jetpack Compose + Material3
- **DI:** Hilt (Dagger)
- **Network:** Retrofit, OkHttp, Gson
- **Gradle:** 8.x
- **AGP (Android Gradle Plugin):** 8.4.x
- **Minimum SDK:** 24 (Android 7.0)

---

## ⚙️ Kurulum ve Çalıştırma
1. Repoyu klonlayın:
   ```bash
   git clone https://github.com/cryptothewinner/QuickReport9.git
   cd QuickReport9
