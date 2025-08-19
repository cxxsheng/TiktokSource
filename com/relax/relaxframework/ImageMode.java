package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ImageMode {
    ScaleToFill("scaleToFill"),
    AspectFit("aspectFit"),
    AspectFill("aspectFill"),
    Center("center");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ImageMode(String str) {
        this.value = str;
    }
}
