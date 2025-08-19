package com.bytedance.locallife.groupon.api;

/* loaded from: classes17.dex */
public enum NearbyHalfType {
    COMMON_HALF("common"),
    POI_HALF("poi"),
    GOODS_HALF("goods"),
    SEARCH_HALF("search"),
    OTHER("other");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    NearbyHalfType(String str) {
        this.value = str;
    }
}
