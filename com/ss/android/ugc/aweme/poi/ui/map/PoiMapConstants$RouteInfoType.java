package com.ss.android.ugc.aweme.poi.ui.map;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PoiMapConstants$RouteInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMapConstants$RouteInfoType[] $VALUES;
    public static final PoiMapConstants$RouteInfoType DRIVE_INFO;
    public static final PoiMapConstants$RouteInfoType MULTI_TAB;
    public static final PoiMapConstants$RouteInfoType NULL;
    public final String value;

    public static EnumEntries<PoiMapConstants$RouteInfoType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PoiMapConstants$RouteInfoType[] values() {
        return (PoiMapConstants$RouteInfoType[]) $VALUES.clone();
    }

    static {
        PoiMapConstants$RouteInfoType poiMapConstants$RouteInfoType = new PoiMapConstants$RouteInfoType("MULTI_TAB", 0, "multi_tab");
        MULTI_TAB = poiMapConstants$RouteInfoType;
        PoiMapConstants$RouteInfoType poiMapConstants$RouteInfoType2 = new PoiMapConstants$RouteInfoType("DRIVE_INFO", 1, "drive_info");
        DRIVE_INFO = poiMapConstants$RouteInfoType2;
        PoiMapConstants$RouteInfoType poiMapConstants$RouteInfoType3 = new PoiMapConstants$RouteInfoType("NULL", 2, "null");
        NULL = poiMapConstants$RouteInfoType3;
        PoiMapConstants$RouteInfoType[] poiMapConstants$RouteInfoTypeArr = {poiMapConstants$RouteInfoType, poiMapConstants$RouteInfoType2, poiMapConstants$RouteInfoType3};
        $VALUES = poiMapConstants$RouteInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMapConstants$RouteInfoTypeArr);
    }

    public static PoiMapConstants$RouteInfoType valueOf(String str) {
        return (PoiMapConstants$RouteInfoType) Enum.valueOf(PoiMapConstants$RouteInfoType.class, str);
    }

    public PoiMapConstants$RouteInfoType(String str, int i, String str2) {
        this.value = str2;
    }
}
