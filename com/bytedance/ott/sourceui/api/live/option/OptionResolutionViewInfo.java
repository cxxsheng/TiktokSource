package com.bytedance.ott.sourceui.api.live.option;

/* loaded from: classes48.dex */
public final class OptionResolutionViewInfo {
    public final String selectedBackgroundColor;
    public final String selectedTextColor;

    public final String getSelectedBackgroundColor() {
        return this.selectedBackgroundColor;
    }

    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public OptionResolutionViewInfo() {
        this(null, null);
    }

    public OptionResolutionViewInfo(String str, String str2) {
        this.selectedTextColor = str;
        this.selectedBackgroundColor = str2;
    }
}
