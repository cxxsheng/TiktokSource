package com.ss.android.ugc.aweme.header;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PoiAnchorContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiAnchorContentType[] $VALUES;
    public static final PoiAnchorContentType BackendType;
    public static final PoiAnchorContentType BusinessDiscount;
    public static final PoiAnchorContentType City;
    public static final PoiAnchorContentType CityUsage;
    public static final PoiAnchorContentType CollectStatus;
    public static final PoiAnchorContentType Country;
    public static final PoiAnchorContentType Coupon;
    public static final PoiAnchorContentType DCD;
    public static final PoiAnchorContentType Distance;
    public static final PoiAnchorContentType FavRst;
    public static final PoiAnchorContentType Friend;
    public static final PoiAnchorContentType GuideArrow;
    public static final PoiAnchorContentType GuideContent;
    public static final PoiAnchorContentType Icon;
    public static final PoiAnchorContentType IndirectService;
    public static final PoiAnchorContentType IndirectSuggestion;
    public static final PoiAnchorContentType Name;
    public static final PoiAnchorContentType Nearby;
    public static final PoiAnchorContentType PoiRank;
    public static final PoiAnchorContentType Service;
    public static final PoiAnchorContentType ServiceIcon;
    public static final PoiAnchorContentType ServiceType;
    public static final PoiAnchorContentType SpuSuggestion;
    public static final PoiAnchorContentType ViewCount;
    public final int value;

    public static EnumEntries<PoiAnchorContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiAnchorContentType[] values() {
        return (PoiAnchorContentType[]) $VALUES.clone();
    }

    static {
        PoiAnchorContentType poiAnchorContentType = new PoiAnchorContentType("Icon", 0, 1);
        Icon = poiAnchorContentType;
        PoiAnchorContentType poiAnchorContentType2 = new PoiAnchorContentType("Name", 1, 2);
        Name = poiAnchorContentType2;
        PoiAnchorContentType poiAnchorContentType3 = new PoiAnchorContentType("City", 2, 3);
        City = poiAnchorContentType3;
        PoiAnchorContentType poiAnchorContentType4 = new PoiAnchorContentType("Distance", 3, 4);
        Distance = poiAnchorContentType4;
        PoiAnchorContentType poiAnchorContentType5 = new PoiAnchorContentType("Nearby", 4, 5);
        Nearby = poiAnchorContentType5;
        PoiAnchorContentType poiAnchorContentType6 = new PoiAnchorContentType("Country", 5, 6);
        Country = poiAnchorContentType6;
        PoiAnchorContentType poiAnchorContentType7 = new PoiAnchorContentType("ViewCount", 6, 7);
        ViewCount = poiAnchorContentType7;
        PoiAnchorContentType poiAnchorContentType8 = new PoiAnchorContentType("IndirectService", 7, 9);
        IndirectService = poiAnchorContentType8;
        PoiAnchorContentType poiAnchorContentType9 = new PoiAnchorContentType("CityUsage", 8, 10);
        CityUsage = poiAnchorContentType9;
        PoiAnchorContentType poiAnchorContentType10 = new PoiAnchorContentType("Service", 9, 11);
        Service = poiAnchorContentType10;
        PoiAnchorContentType poiAnchorContentType11 = new PoiAnchorContentType("DCD", 10, 12);
        DCD = poiAnchorContentType11;
        PoiAnchorContentType poiAnchorContentType12 = new PoiAnchorContentType("PoiRank", 11, 13);
        PoiRank = poiAnchorContentType12;
        PoiAnchorContentType poiAnchorContentType13 = new PoiAnchorContentType("Coupon", 12, 14);
        Coupon = poiAnchorContentType13;
        PoiAnchorContentType poiAnchorContentType14 = new PoiAnchorContentType("BackendType", 13, 15);
        BackendType = poiAnchorContentType14;
        PoiAnchorContentType poiAnchorContentType15 = new PoiAnchorContentType("FavRst", 14, 16);
        FavRst = poiAnchorContentType15;
        PoiAnchorContentType poiAnchorContentType16 = new PoiAnchorContentType("IndirectSuggestion", 15, 17);
        IndirectSuggestion = poiAnchorContentType16;
        PoiAnchorContentType poiAnchorContentType17 = new PoiAnchorContentType("CollectStatus", 16, 18);
        CollectStatus = poiAnchorContentType17;
        PoiAnchorContentType poiAnchorContentType18 = new PoiAnchorContentType("Friend", 17, 19);
        Friend = poiAnchorContentType18;
        PoiAnchorContentType poiAnchorContentType19 = new PoiAnchorContentType("SpuSuggestion", 18, 20);
        SpuSuggestion = poiAnchorContentType19;
        PoiAnchorContentType poiAnchorContentType20 = new PoiAnchorContentType("BusinessDiscount", 19, 21);
        BusinessDiscount = poiAnchorContentType20;
        PoiAnchorContentType poiAnchorContentType21 = new PoiAnchorContentType("ServiceIcon", 20, 22);
        ServiceIcon = poiAnchorContentType21;
        PoiAnchorContentType poiAnchorContentType22 = new PoiAnchorContentType("ServiceType", 21, 23);
        ServiceType = poiAnchorContentType22;
        PoiAnchorContentType poiAnchorContentType23 = new PoiAnchorContentType("GuideContent", 22, 24);
        GuideContent = poiAnchorContentType23;
        PoiAnchorContentType poiAnchorContentType24 = new PoiAnchorContentType("GuideArrow", 23, 25);
        GuideArrow = poiAnchorContentType24;
        PoiAnchorContentType[] poiAnchorContentTypeArr = {poiAnchorContentType, poiAnchorContentType2, poiAnchorContentType3, poiAnchorContentType4, poiAnchorContentType5, poiAnchorContentType6, poiAnchorContentType7, poiAnchorContentType8, poiAnchorContentType9, poiAnchorContentType10, poiAnchorContentType11, poiAnchorContentType12, poiAnchorContentType13, poiAnchorContentType14, poiAnchorContentType15, poiAnchorContentType16, poiAnchorContentType17, poiAnchorContentType18, poiAnchorContentType19, poiAnchorContentType20, poiAnchorContentType21, poiAnchorContentType22, poiAnchorContentType23, poiAnchorContentType24};
        $VALUES = poiAnchorContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiAnchorContentTypeArr);
    }

    public static PoiAnchorContentType valueOf(String str) {
        return (PoiAnchorContentType) Enum.valueOf(PoiAnchorContentType.class, str);
    }

    public PoiAnchorContentType(String str, int i, int i2) {
        this.value = i2;
    }
}
