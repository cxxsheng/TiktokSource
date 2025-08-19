package com.ss.android.ugc.aweme.poi.screenshot;

/* loaded from: classes26.dex */
public enum PoiScreenshotType {
    POI(1),
    TRADE(2),
    UGC_RATE(3),
    MAP(4),
    FEED(5),
    LIVE(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PoiScreenshotType(int i) {
        this.value = i;
    }
}
