package com.dragon.reader.lib.dispatcher.config;

/* loaded from: classes43.dex */
public interface IConfigChangedListener {
    void onAutoPageSpeedChanged(int i);

    void onAutoPageStateChanged(int i);

    void onEyeProtectionChanged();

    void onFontStyleChanged(String str);

    void onLineSpaceChanged(int i);

    void onPageTurnModeChanged(int i, int i2);

    void onTextSizeChanged(int i, int i2);

    void onThemeChanged(int i);
}
