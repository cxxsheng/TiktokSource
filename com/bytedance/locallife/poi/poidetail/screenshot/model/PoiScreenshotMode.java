package com.bytedance.locallife.poi.poidetail.screenshot.model;

/* loaded from: classes13.dex */
public enum PoiScreenshotMode {
    FULL_SCREEN(1),
    HALF_SCREEN(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PoiScreenshotMode(int i) {
        this.value = i;
    }
}
