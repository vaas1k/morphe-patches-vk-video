> [!IMPORTANT]
> Этот репозиторий **переехал и заархивирован**. Все патчи (YouTube add-on, VK Видео, VK Видео Android TV и VK Zen) теперь собираются в едином монорепозитории **[vaas1k/morphe-patches](https://github.com/vaas1k/morphe-patches)**.
>
> Новый URL источника для Morphe Manager:
> ```text
> https://raw.githubusercontent.com/vaas1k/morphe-patches/main/patches-bundle.json
> ```

<div align="center">

<img src="assets/banner.svg" alt="VK Video Morphe" width="100%">

<p>
  <img src="https://img.shields.io/github/v/release/vaas1k/morphe-patches-vk-video?style=flat-square" alt="релиз">
  <img src="https://img.shields.io/github/license/vaas1k/morphe-patches-vk-video?style=flat-square" alt="лицензия">
  <img src="https://img.shields.io/github/languages/top/vaas1k/morphe-patches-vk-video?style=flat-square" alt="язык">
  <img src="https://img.shields.io/github/stars/vaas1k/morphe-patches-vk-video?style=flat-square" alt="звёзды">
</p>

<p>
  <a href="https://github.com/vaas1k/morphe-patches-vk-video/releases/latest"><b>⬇️ Скачать</b></a> ·
  <a href="https://github.com/vaas1k/morphe-patches-vk-video/releases">📦 Все релизы</a>
</p>

</div>

## ⬇️ Скачать

| Файл | Описание | Ссылка |
|---|---|---|
| `patches-1.8.0.mpp` | Бандл патчей Morphe для «VK Видео» и Android TV | [Скачать](https://github.com/vaas1k/morphe-patches-vk-video/releases/download/v1.8.0/patches-1.8.0.mpp) |

> Поддерживаемые версии VK Видео: **2.4**, **2.3**, **2.2**, **2.0**, **1.168**.  
> Поддерживаемые версии VK Видео для Android TV (`com.vk.tv`): **2.129**.

## 🛡️ Проверка на вирусы

<!-- AV_SCAN_START -->
[![Jotti AV: 0/14 угроз](https://img.shields.io/badge/Jotti%20AV-0%2F14%20%D1%83%D0%B3%D1%80%D0%BE%D0%B7-brightgreen?style=flat-square)](https://virusscan.jotti.org/ru-RU/filescanjob/t4g9opfed0)

| Файл | Релиз | Результат | Дата проверки | SHA-256 | Отчёт |
|---|---|---|---|---|---|
| `patches-1.8.0.mpp` | `v1.8.0` | Чисто (`0/14` угроз) | 25 декабря 2026 г. в 13:53:47 GMT+1 | `2c62e2ae6e270786e09bba846f8b289fc409e71c65c55a881d4984b9a7515156` | [Открыть отчёт на Jotti ↗](https://virusscan.jotti.org/ru-RU/filescanjob/t4g9opfed0) |

<details>
<summary>Подробные результаты (14 антивирусов)</summary>

| Антивирус | Базы | Вердикт |
|---|---|---|
| Avast | 25 дек. 2026 г. | Чисто |
| BitDefender | 25 дек. 2026 г. | Чисто |
| ClamAV | 24 дек. 2026 г. | Чисто |
| Cyren | 25 дек. 2026 г. | Чисто |
| Dr. Web | 25 дек. 2026 г. | Чисто |
| eScan | 25 дек. 2026 г. | Чисто |
| Fortinet | 25 дек. 2026 г. | Чисто |
| G DATA | 25 дек. 2026 г. | Чисто |
| Ikarus | 25 дек. 2026 г. | Чисто |
| K7 AV | 25 дек. 2026 г. | Чисто |
| Kaspersky | 25 дек. 2026 г. | Чисто |
| Trend Micro | 24 дек. 2026 г. | Чисто |
| VBA32 | 25 дек. 2026 г. | Чисто |
| ZXCore | 25 дек. 2026 г. | Чисто |

</details>
<!-- AV_SCAN_END -->

---

## Описание

Набор патчей Morphe для официального Android-клиента «VK Видео» (`com.vk.vkvideo`).

### Патчи (13)

- **Video ad-blocker** — блокировка прероллов, мидроллов, построллов, рекламных оверлеев и промо-карточек под видео.
- **Feed ad-block** — удаление нативных рекламных карточек MyTarget из ленты рекомендаций.
- **Video banner ad-block** — скрытие рекламного баннера под плеером.
- **Expand Read More** — автоматическое разворачивание сокращённых заголовков, описаний, комментариев и текстов клипов.
- **Unlimited background playback** — снятие 30-минутного лимита и paywall на фоновое воспроизведение.
- **Video quality preference** — выбор разрешения по умолчанию (Авто, 1080p, 720p, 480p, 360p) с сохранением ручного выбора в плеере.
- **Bypass security and package checks** — обход проверок пакета, AuthBridge, BuildInfo, сканера «опасных приложений» и VPN-флага.
- **Bypass VPN detection** — подмена проверок VPN и системных proxy-свойств.
- **Native anti-tamper bypass** — структурный обход нативных проверок целостности в `libvkcore.so` и `libvkmedia.so` (через ELF64 PLT-стаб `_exit`).
- **Disable telemetry** — отключение MyTracker.
- **Fix Tracer manifest for clone** — подмена `applicationId()` в `TracerManifest` под имя пакета клона (фикс краша при входе).
- **Clone app** — клонирование пакета в `com.vk.vkvideo.morphe` (включая строковые authority провайдеров) для установки рядом с оригиналом.
- **App icon colors** — перекраска адаптивной иконки лаунчера (включая генерацию векторных слоёв из monochrome-иконки в 2.x).

### Установка

Добавьте репозиторий в Morphe Manager как удалённый источник:

```
https://github.com/vaas1k/morphe-patches-vk-video
```

### Сборка

```bash
./gradlew :patches:buildAndroid --no-daemon
```

Готовый бандл появляется в `patches/build/libs/patches-*.mpp`.

### Лицензия

GNU General Public License v3.0 — см. [LICENSE](LICENSE).
