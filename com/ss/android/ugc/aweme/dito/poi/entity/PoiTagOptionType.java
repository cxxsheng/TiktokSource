package com.ss.android.ugc.aweme.dito.poi.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PoiTagOptionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiTagOptionType[] $VALUES;
    public static final PoiTagOptionType All;
    public static final PoiTagOptionType BackendTypeTag;
    public static final PoiTagOptionType CityLiveTag;
    public static final PoiTagOptionType CityMallTag;
    public static final PoiTagOptionType CitySearchPageHotTag;
    public static final PoiTagOptionType CityTravelGuideLine;
    public static final PoiTagOptionType CityTravelOnSite;
    public static final PoiTagOptionType CityTravelRecentOnSite;
    public static final PoiTagOptionType Hot;
    public final int value;

    public static EnumEntries<PoiTagOptionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiTagOptionType[] values() {
        return (PoiTagOptionType[]) $VALUES.clone();
    }

    static {
        PoiTagOptionType poiTagOptionType = new PoiTagOptionType("All", 0, 1);
        All = poiTagOptionType;
        PoiTagOptionType poiTagOptionType2 = new PoiTagOptionType("Hot", 1, 2);
        Hot = poiTagOptionType2;
        PoiTagOptionType poiTagOptionType3 = new PoiTagOptionType("BackendTypeTag", 2, 3);
        BackendTypeTag = poiTagOptionType3;
        PoiTagOptionType poiTagOptionType4 = new PoiTagOptionType("CityLiveTag", 3, 4);
        CityLiveTag = poiTagOptionType4;
        PoiTagOptionType poiTagOptionType5 = new PoiTagOptionType("CitySearchPageHotTag", 4, 5);
        CitySearchPageHotTag = poiTagOptionType5;
        PoiTagOptionType poiTagOptionType6 = new PoiTagOptionType("CityMallTag", 5, 6);
        CityMallTag = poiTagOptionType6;
        PoiTagOptionType poiTagOptionType7 = new PoiTagOptionType("CityTravelOnSite", 6, 7);
        CityTravelOnSite = poiTagOptionType7;
        PoiTagOptionType poiTagOptionType8 = new PoiTagOptionType("CityTravelGuideLine", 7, 8);
        CityTravelGuideLine = poiTagOptionType8;
        PoiTagOptionType poiTagOptionType9 = new PoiTagOptionType("CityTravelRecentOnSite", 8, 9);
        CityTravelRecentOnSite = poiTagOptionType9;
        PoiTagOptionType[] poiTagOptionTypeArr = {poiTagOptionType, poiTagOptionType2, poiTagOptionType3, poiTagOptionType4, poiTagOptionType5, poiTagOptionType6, poiTagOptionType7, poiTagOptionType8, poiTagOptionType9};
        $VALUES = poiTagOptionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiTagOptionTypeArr);
    }

    public static PoiTagOptionType valueOf(String str) {
        return (PoiTagOptionType) Enum.valueOf(PoiTagOptionType.class, str);
    }

    public PoiTagOptionType(String str, int i, int i2) {
        this.value = i2;
    }
}
