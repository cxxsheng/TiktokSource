package com.ss.android.ugc.aweme.poi.bean;

/* loaded from: classes32.dex */
public enum PoiUgcSearchOptionType {
    SORT_BY(1),
    FILTER_BY(2),
    IMPRESSION(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PoiUgcSearchOptionType(int i) {
        this.value = i;
    }
}
