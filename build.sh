#!/bin/bash
set -eu
mkdir -p build/classes build/dex
aapt2 compile --dir res -o build/compiled.zip
aapt2 link -I "$ANDROID_JAR" --manifest AndroidManifest.xml -A assets -o build/app.apk build/compiled.zip
javac --release 8 -classpath "$ANDROID_JAR" -d build/classes Main.java
d8 --min-api 26 --lib "$ANDROID_JAR" --output build/dex build/classes/app/simplekurs/mobile/*.class
zip -jq build/app.apk build/dex/classes.dex
zipalign -f 4 build/app.apk build/aligned.apk
apksigner sign --ks "$KEYSTORE" --ks-pass "file:$PASSWORD_FILE" --out build/Pocket-Rates.apk build/aligned.apk
apksigner verify build/Pocket-Rates.apk
