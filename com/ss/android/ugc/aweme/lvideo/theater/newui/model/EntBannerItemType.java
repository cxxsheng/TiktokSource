package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import X.C09IM;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EntBannerItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntBannerItemType[] $VALUES;
    public static final C09IM Companion;
    public static final EntBannerItemType HISTORY_MORE;
    public static final EntBannerItemType LINK;
    public static final EntBannerItemType LIVE;
    public static final EntBannerItemType LONG_VIDEO;
    public static final EntBannerItemType SERIES;
    public static final EntBannerItemType UNKNOWN;
    public static final Map<Integer, EntBannerItemType> map;
    public final String mobMsg;
    public final int value;

    public static EnumEntries<EntBannerItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getMobMsg() {
        return this.mobMsg;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntBannerItemType[] values() {
        return (EntBannerItemType[]) $VALUES.clone();
    }

    static {
        EntBannerItemType entBannerItemType = new EntBannerItemType("HISTORY_MORE", 0, -123456, "");
        HISTORY_MORE = entBannerItemType;
        EntBannerItemType entBannerItemType2 = new EntBannerItemType("UNKNOWN", 1, -9999999, "");
        UNKNOWN = entBannerItemType2;
        EntBannerItemType entBannerItemType3 = new EntBannerItemType("LONG_VIDEO", 2, 1, "album");
        LONG_VIDEO = entBannerItemType3;
        EntBannerItemType entBannerItemType4 = new EntBannerItemType("SERIES", 3, 2, "playlet");
        SERIES = entBannerItemType4;
        EntBannerItemType entBannerItemType5 = new EntBannerItemType("LIVE", 4, 3, "live");
        LIVE = entBannerItemType5;
        EntBannerItemType entBannerItemType6 = new EntBannerItemType("LINK", 5, 4, "activity_card");
        LINK = entBannerItemType6;
        EntBannerItemType[] entBannerItemTypeArr = {entBannerItemType, entBannerItemType2, entBannerItemType3, entBannerItemType4, entBannerItemType5, entBannerItemType6};
        $VALUES = entBannerItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entBannerItemTypeArr);
        Companion = new C09IM();
        EntBannerItemType[] entBannerItemTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(entBannerItemTypeArrValues.length), 16));
        for (EntBannerItemType entBannerItemType7 : entBannerItemTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(entBannerItemType7.value), entBannerItemType7);
        }
        map = linkedHashMap;
    }

    public static EntBannerItemType valueOf(String str) {
        return (EntBannerItemType) Enum.valueOf(EntBannerItemType.class, str);
    }

    public EntBannerItemType(String str, int i, int i2, String str2) {
        this.value = i2;
        this.mobMsg = str2;
    }
}
