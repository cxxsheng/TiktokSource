package com.ss.android.ugc.aweme.feed.model.poi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class PoiEntryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiEntryType[] $VALUES;
    public static final PoiEntryType ENTRY_TYPE_LIFE_MALL;
    public static final PoiEntryType ENTRY_TYPE_POI_DETAIL;
    public static final PoiEntryType ENTRY_TYPE_UNKNOWN;
    public final int type;

    public static EnumEntries<PoiEntryType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PoiEntryType[] values() {
        return (PoiEntryType[]) $VALUES.clone();
    }

    static {
        PoiEntryType poiEntryType = new PoiEntryType("ENTRY_TYPE_UNKNOWN", 0, 0);
        ENTRY_TYPE_UNKNOWN = poiEntryType;
        PoiEntryType poiEntryType2 = new PoiEntryType("ENTRY_TYPE_POI_DETAIL", 1, 1);
        ENTRY_TYPE_POI_DETAIL = poiEntryType2;
        PoiEntryType poiEntryType3 = new PoiEntryType("ENTRY_TYPE_LIFE_MALL", 2, 2);
        ENTRY_TYPE_LIFE_MALL = poiEntryType3;
        PoiEntryType[] poiEntryTypeArr = {poiEntryType, poiEntryType2, poiEntryType3};
        $VALUES = poiEntryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiEntryTypeArr);
    }

    public static PoiEntryType valueOf(String str) {
        return (PoiEntryType) Enum.valueOf(PoiEntryType.class, str);
    }

    public PoiEntryType(String str, int i, int i2) {
        this.type = i2;
    }
}
