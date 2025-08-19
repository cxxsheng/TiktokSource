package com.bytedance.locallife.poi.dito.poi.entity;

/* loaded from: classes38.dex */
public enum PoiTagOptionType {
    All(1),
    Hot(2),
    BackendTypeTag(3),
    CityLiveTag(4),
    CitySearchPageHotTag(5),
    CityMallTag(6),
    CityTravelOnSite(7),
    CityTravelGuideLine(8),
    CityTravelRecentOnSite(9);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PoiTagOptionType(int i) {
        this.value = i;
    }
}
