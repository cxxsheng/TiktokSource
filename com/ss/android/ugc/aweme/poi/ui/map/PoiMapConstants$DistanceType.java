package com.ss.android.ugc.aweme.poi.ui.map;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PoiMapConstants$DistanceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMapConstants$DistanceType[] $VALUES;
    public static final PoiMapConstants$DistanceType LOCAL;
    public static final PoiMapConstants$DistanceType NEARBY;
    public static final PoiMapConstants$DistanceType NO_TRANS;
    public static final PoiMapConstants$DistanceType NULL;
    public final String value;

    public static EnumEntries<PoiMapConstants$DistanceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PoiMapConstants$DistanceType[] values() {
        return (PoiMapConstants$DistanceType[]) $VALUES.clone();
    }

    static {
        PoiMapConstants$DistanceType poiMapConstants$DistanceType = new PoiMapConstants$DistanceType("LOCAL", 0, "local");
        LOCAL = poiMapConstants$DistanceType;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType2 = new PoiMapConstants$DistanceType("NEARBY", 1, "nearby");
        NEARBY = poiMapConstants$DistanceType2;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType3 = new PoiMapConstants$DistanceType("NO_TRANS", 2, "no_trans");
        NO_TRANS = poiMapConstants$DistanceType3;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType4 = new PoiMapConstants$DistanceType("NULL", 3, "null");
        NULL = poiMapConstants$DistanceType4;
        PoiMapConstants$DistanceType[] poiMapConstants$DistanceTypeArr = {poiMapConstants$DistanceType, poiMapConstants$DistanceType2, poiMapConstants$DistanceType3, poiMapConstants$DistanceType4};
        $VALUES = poiMapConstants$DistanceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMapConstants$DistanceTypeArr);
    }

    public static PoiMapConstants$DistanceType valueOf(String str) {
        return (PoiMapConstants$DistanceType) Enum.valueOf(PoiMapConstants$DistanceType.class, str);
    }

    public PoiMapConstants$DistanceType(String str, int i, String str2) {
        this.value = str2;
    }
}
