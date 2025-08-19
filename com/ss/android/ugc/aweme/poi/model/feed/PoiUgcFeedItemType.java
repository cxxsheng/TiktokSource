package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PoiUgcFeedItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiUgcFeedItemType[] $VALUES;
    public static final PoiUgcFeedItemType POI_TAG_RATE;
    public static final PoiUgcFeedItemType POI_UGC_AWEME;
    public final int value;

    public static EnumEntries<PoiUgcFeedItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiUgcFeedItemType[] values() {
        return (PoiUgcFeedItemType[]) $VALUES.clone();
    }

    static {
        PoiUgcFeedItemType poiUgcFeedItemType = new PoiUgcFeedItemType("POI_TAG_RATE", 0, 1);
        POI_TAG_RATE = poiUgcFeedItemType;
        PoiUgcFeedItemType poiUgcFeedItemType2 = new PoiUgcFeedItemType("POI_UGC_AWEME", 1, 2);
        POI_UGC_AWEME = poiUgcFeedItemType2;
        PoiUgcFeedItemType[] poiUgcFeedItemTypeArr = {poiUgcFeedItemType, poiUgcFeedItemType2};
        $VALUES = poiUgcFeedItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiUgcFeedItemTypeArr);
    }

    public static PoiUgcFeedItemType valueOf(String str) {
        return (PoiUgcFeedItemType) Enum.valueOf(PoiUgcFeedItemType.class, str);
    }

    public PoiUgcFeedItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
