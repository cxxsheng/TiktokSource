package com.bytedance.locallife.aweme.groupon.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyHalfType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyHalfType[] $VALUES;
    public static final NearbyHalfType COMMON_HALF;
    public static final NearbyHalfType GOODS_HALF;
    public static final NearbyHalfType OTHER;
    public static final NearbyHalfType POI_HALF;
    public static final NearbyHalfType SEARCH_HALF;
    public final String value;

    public static EnumEntries<NearbyHalfType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NearbyHalfType[] values() {
        return (NearbyHalfType[]) $VALUES.clone();
    }

    static {
        NearbyHalfType nearbyHalfType = new NearbyHalfType("COMMON_HALF", 0, "common");
        COMMON_HALF = nearbyHalfType;
        NearbyHalfType nearbyHalfType2 = new NearbyHalfType("POI_HALF", 1, "poi");
        POI_HALF = nearbyHalfType2;
        NearbyHalfType nearbyHalfType3 = new NearbyHalfType("GOODS_HALF", 2, "goods");
        GOODS_HALF = nearbyHalfType3;
        NearbyHalfType nearbyHalfType4 = new NearbyHalfType("SEARCH_HALF", 3, "search");
        SEARCH_HALF = nearbyHalfType4;
        NearbyHalfType nearbyHalfType5 = new NearbyHalfType("OTHER", 4, "other");
        OTHER = nearbyHalfType5;
        NearbyHalfType[] nearbyHalfTypeArr = {nearbyHalfType, nearbyHalfType2, nearbyHalfType3, nearbyHalfType4, nearbyHalfType5};
        $VALUES = nearbyHalfTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyHalfTypeArr);
    }

    public static NearbyHalfType valueOf(String str) {
        return (NearbyHalfType) Enum.valueOf(NearbyHalfType.class, str);
    }

    public NearbyHalfType(String str, int i, String str2) {
        this.value = str2;
    }
}
