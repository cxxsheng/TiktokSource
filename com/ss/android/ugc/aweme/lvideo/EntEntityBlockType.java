package com.ss.android.ugc.aweme.lvideo;

import X.C2388509Hk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EntEntityBlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntEntityBlockType[] $VALUES;
    public static final EntEntityBlockType BANNER;
    public static final C2388509Hk Companion;
    public static final EntEntityBlockType GUIDE;
    public static final EntEntityBlockType HISTORY;
    public static final EntEntityBlockType HOT_LIVE;
    public static final EntEntityBlockType KING_KONG;
    public static final EntEntityBlockType UNKNOWN;
    public static final Map<Integer, EntEntityBlockType> map;
    public final int value;

    public static EnumEntries<EntEntityBlockType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntEntityBlockType[] values() {
        return (EntEntityBlockType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.09Hk] */
    static {
        EntEntityBlockType entEntityBlockType = new EntEntityBlockType("UNKNOWN", 0, -9999999);
        UNKNOWN = entEntityBlockType;
        EntEntityBlockType entEntityBlockType2 = new EntEntityBlockType("BANNER", 1, 1);
        BANNER = entEntityBlockType2;
        EntEntityBlockType entEntityBlockType3 = new EntEntityBlockType("KING_KONG", 2, 2);
        KING_KONG = entEntityBlockType3;
        EntEntityBlockType entEntityBlockType4 = new EntEntityBlockType("HISTORY", 3, 3);
        HISTORY = entEntityBlockType4;
        EntEntityBlockType entEntityBlockType5 = new EntEntityBlockType("HOT_LIVE", 4, 4);
        HOT_LIVE = entEntityBlockType5;
        EntEntityBlockType entEntityBlockType6 = new EntEntityBlockType("GUIDE", 5, 5);
        GUIDE = entEntityBlockType6;
        EntEntityBlockType[] entEntityBlockTypeArr = {entEntityBlockType, entEntityBlockType2, entEntityBlockType3, entEntityBlockType4, entEntityBlockType5, entEntityBlockType6};
        $VALUES = entEntityBlockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entEntityBlockTypeArr);
        Companion = new Object() { // from class: X.09Hk
        };
        EntEntityBlockType[] entEntityBlockTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(entEntityBlockTypeArrValues.length), 16));
        for (EntEntityBlockType entEntityBlockType7 : entEntityBlockTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(entEntityBlockType7.value), entEntityBlockType7);
        }
        map = linkedHashMap;
    }

    public static EntEntityBlockType valueOf(String str) {
        return (EntEntityBlockType) Enum.valueOf(EntEntityBlockType.class, str);
    }

    public EntEntityBlockType(String str, int i, int i2) {
        this.value = i2;
    }
}
