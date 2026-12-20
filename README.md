<div align="center">

# Pocket Rates

**One amount. All your currencies at a glance.**

[Download the Android APK](https://github.com/teriall/pocket-rates/releases/latest) · Android 8.0+ · English

<img src="docs/converter.png" width="290" alt="Pocket Rates on a Pixel 9a showing 100 Russian rubles in Polish zlotys, US dollars and euros">

</div>

Pocket Rates opens straight to the converter. Type a price once and see what it costs in every currency on your list. No ads, accounts or tracking.

### Make it yours

- **Switch currencies** by tapping any result. The selected currency becomes the input.
- **Find a currency** by name or three-letter code under **Add another currency**.
- **Arrange your list** by holding and dragging a row. Tap a currency code to move, replace or remove it. Tap outside the menu to dismiss it.

### On the road

Open the app online once before you travel. Pocket Rates saves the full rate table, so you can even add currencies in airplane mode. The date below the list tells you how recent the rates are.

[ExchangeRate-API](https://www.exchangerate-api.com/) publishes daily reference rates. Pocket Rates checks for updates at launch. Your amount and currency list stay on your device. Your bank may apply a different rate or charge fees.

### Install

Download **Pocket-Rates.apk** from the [latest release](https://github.com/teriall/pocket-rates/releases/latest), open it on Android and choose **Install**. To keep your saved currencies, install updates over the existing app.

### Build from source

Use JDK 17, Android SDK Platform 36.1 and Build Tools 36.1.0. Add the build tools to your PATH and set these environment variables.

| Variable | Path |
| --- | --- |
| ANDROID_JAR | Platform android.jar |
| KEYSTORE | Your signing keystore |
| PASSWORD_FILE | Local file containing the keystore password |

Run `bash build.sh` from the project root. The script signs and verifies `build/Pocket-Rates.apk`. Keep your signing files outside the repository.
