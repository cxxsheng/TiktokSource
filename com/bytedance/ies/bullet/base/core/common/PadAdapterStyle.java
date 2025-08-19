package com.bytedance.ies.bullet.base.core.common;

/* loaded from: classes26.dex */
public enum PadAdapterStyle {
    WIDTH_PERCENT("width_percent"),
    UNIFORM_STYLE("uniform_style"),
    CHANNEL_STYLE("channel_style"),
    NONE("none");

    public final String style;

    public final String getStyle() {
        return this.style;
    }

    PadAdapterStyle(String str) {
        this.style = str;
    }
}
