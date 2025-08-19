package com.bytedance.ott.sourceui.api.live.option.suboption;

/* loaded from: classes48.dex */
public final class OptionDeviceSelectedUIInfo {
    public final String backgroundColor;
    public final String backgroundGradientColor;
    public final String backgroundImageUrl;
    public Integer defaultBackgroundRes;
    public final String selectedColor;

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final Integer getDefaultBackgroundRes() {
        return this.defaultBackgroundRes;
    }

    public final String getSelectedColor() {
        return this.selectedColor;
    }

    public OptionDeviceSelectedUIInfo() {
        this(null, null, null, null, null);
    }

    public final void setDefaultBackgroundRes(Integer num) {
        this.defaultBackgroundRes = num;
    }

    public OptionDeviceSelectedUIInfo(String str, String str2, String str3, String str4, Integer num) {
        this.backgroundColor = str;
        this.backgroundGradientColor = str2;
        this.backgroundImageUrl = str3;
        this.selectedColor = str4;
        this.defaultBackgroundRes = num;
    }
}
