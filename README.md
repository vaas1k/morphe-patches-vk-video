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
| `patches-1.7.1.mpp` | Бандл патчей Morphe для «VK Видео» | [Скачать](https://github.com/vaas1k/morphe-patches-vk-video/releases/download/v1.7.1/patches-1.7.1.mpp) |

> Поддерживаемые версии VK Видео: **2.4**, **2.3**, **2.2**, **2.0**, **1.168**.

## 🛡️ Проверка на вирусы

<!-- AV_SCAN_START -->
_Отчёт о проверке публикуется автоматически при выпуске релиза._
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
