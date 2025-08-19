package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import X.C09G7;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EntFeedItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntFeedItemType[] $VALUES;
    public static final EntFeedItemType APPOINT;
    public static final EntFeedItemType CMS;
    public static final C09G7 Companion;
    public static final EntFeedItemType LONG_VIDEO;
    public static final EntFeedItemType SERIES;
    public static final EntFeedItemType UNKNOWN;
    public static final Map<Integer, EntFeedItemType> map;
    public final String mobMsg;
    public final int value;

    public static EnumEntries<EntFeedItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getMobMsg() {
        return this.mobMsg;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntFeedItemType[] values() {
        return (EntFeedItemType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.09G7] */
    static {
        EntFeedItemType entFeedItemType = new EntFeedItemType("UNKNOWN", 0, -123456674, "unknown");
        UNKNOWN = entFeedItemType;
        EntFeedItemType entFeedItemType2 = new EntFeedItemType("LONG_VIDEO", 1, 1, "album");
        LONG_VIDEO = entFeedItemType2;
        EntFeedItemType entFeedItemType3 = new EntFeedItemType("SERIES", 2, 2, "playlet");
        SERIES = entFeedItemType3;
        EntFeedItemType entFeedItemType4 = new EntFeedItemType("CMS", 3, 3, "");
        CMS = entFeedItemType4;
        EntFeedItemType entFeedItemType5 = new EntFeedItemType("APPOINT", 4, 4, "album");
        APPOINT = entFeedItemType5;
        EntFeedItemType[] entFeedItemTypeArr = {entFeedItemType, entFeedItemType2, entFeedItemType3, entFeedItemType4, entFeedItemType5};
        $VALUES = entFeedItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entFeedItemTypeArr);
        Companion = new Object() { // from class: X.09G7
        };
        EntFeedItemType[] entFeedItemTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(entFeedItemTypeArrValues.length), 16));
        for (EntFeedItemType entFeedItemType6 : entFeedItemTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(entFeedItemType6.value), entFeedItemType6);
        }
        map = linkedHashMap;
    }

    public static EntFeedItemType valueOf(String str) {
        return (EntFeedItemType) Enum.valueOf(EntFeedItemType.class, str);
    }

    public EntFeedItemType(String str, int i, int i2, String str2) {
        this.value = i2;
        this.mobMsg = str2;
    }
}
