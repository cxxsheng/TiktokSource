package com.ss.android.ugc.aweme.poi.ui.map;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PoiMapConstants$PoiMapStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiMapConstants$PoiMapStyle[] $VALUES;
    public static final PoiMapConstants$PoiMapStyle NORMAL;
    public static final PoiMapConstants$PoiMapStyle SIMPLE;
    public final int value;

    public static EnumEntries<PoiMapConstants$PoiMapStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiMapConstants$PoiMapStyle[] values() {
        return (PoiMapConstants$PoiMapStyle[]) $VALUES.clone();
    }

    static {
        PoiMapConstants$PoiMapStyle poiMapConstants$PoiMapStyle = new PoiMapConstants$PoiMapStyle("NORMAL", 0, 0);
        NORMAL = poiMapConstants$PoiMapStyle;
        PoiMapConstants$PoiMapStyle poiMapConstants$PoiMapStyle2 = new PoiMapConstants$PoiMapStyle("SIMPLE", 1, 1);
        SIMPLE = poiMapConstants$PoiMapStyle2;
        PoiMapConstants$PoiMapStyle[] poiMapConstants$PoiMapStyleArr = {poiMapConstants$PoiMapStyle, poiMapConstants$PoiMapStyle2};
        $VALUES = poiMapConstants$PoiMapStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiMapConstants$PoiMapStyleArr);
    }

    public static PoiMapConstants$PoiMapStyle valueOf(String str) {
        return (PoiMapConstants$PoiMapStyle) Enum.valueOf(PoiMapConstants$PoiMapStyle.class, str);
    }

    public PoiMapConstants$PoiMapStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
