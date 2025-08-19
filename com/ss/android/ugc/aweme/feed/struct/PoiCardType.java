package com.ss.android.ugc.aweme.feed.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PoiCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiCardType[] $VALUES;
    public static final PoiCardType POI_MAIL_CARD;
    public static final PoiCardType POI_MULTI_DETAIL_CARD;
    public static final PoiCardType POI_SINGLE_DETAIL_CARD;
    public static final PoiCardType UNKNOWN;
    public final int value;

    public static EnumEntries<PoiCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiCardType[] values() {
        return (PoiCardType[]) $VALUES.clone();
    }

    static {
        PoiCardType poiCardType = new PoiCardType("UNKNOWN", 0, 0);
        UNKNOWN = poiCardType;
        PoiCardType poiCardType2 = new PoiCardType("POI_MAIL_CARD", 1, 1);
        POI_MAIL_CARD = poiCardType2;
        PoiCardType poiCardType3 = new PoiCardType("POI_SINGLE_DETAIL_CARD", 2, 2);
        POI_SINGLE_DETAIL_CARD = poiCardType3;
        PoiCardType poiCardType4 = new PoiCardType("POI_MULTI_DETAIL_CARD", 3, 3);
        POI_MULTI_DETAIL_CARD = poiCardType4;
        PoiCardType[] poiCardTypeArr = {poiCardType, poiCardType2, poiCardType3, poiCardType4};
        $VALUES = poiCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiCardTypeArr);
    }

    public static PoiCardType valueOf(String str) {
        return (PoiCardType) Enum.valueOf(PoiCardType.class, str);
    }

    public PoiCardType(String str, int i, int i2) {
        this.value = i2;
    }
}
