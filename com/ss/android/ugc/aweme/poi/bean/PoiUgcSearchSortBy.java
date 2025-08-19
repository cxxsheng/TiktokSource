package com.ss.android.ugc.aweme.poi.bean;

/* loaded from: classes32.dex */
public enum PoiUgcSearchSortBy {
    SERVER_DEFAULT(1),
    PUBLISHED_TIME_DESC(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PoiUgcSearchSortBy(int i) {
        this.value = i;
    }
}
