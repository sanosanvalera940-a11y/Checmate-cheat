# ChessMate Assistant

Внешний ассистент для локального Android-клиента «Шахматы»: авто-запуск при открытии игры,
захват экрана (MediaProjection), распознавание доски (il2cpp-free, только по пикселям),
Stockfish, плавающая стрелка лучшего хода.

## Сборка
1. Положить `libstockfish.so` в `app/src/main/jniLibs/arm64-v8a/`.
2. `./gradlew assembleRelease`
3. Установить APK, выдать:
   - MediaProjection (кнопка в приложении)
   - Overlay permission
   - Accessibility (для авто-запуска)
4. Откалибровать профиль доски (`BoardProfile`) по скриншоту партии.

## Ограничения
- Требуется офлайн/AI-режим. Онлайн-рейтинг — нарушение fair-play.
- Классификатор фигур — шаблоны/CNN, требует валидации на конкретной теме.
