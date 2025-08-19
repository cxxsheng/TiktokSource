package com.bytedance.livesdk.profile.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class VSItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VSItemType[] $VALUES;
    public static final VSItemType FIRST_SHOW;
    public static final VSItemType REPLAY;
    public static final VSItemType UNKNOWN;
    public static final VSItemType VS_LIVE;

    public static EnumEntries<VSItemType> getEntries() {
        return $ENTRIES;
    }

    public static VSItemType[] values() {
        return (VSItemType[]) $VALUES.clone();
    }

    static {
        VSItemType vSItemType = new VSItemType("UNKNOWN", 0);
        UNKNOWN = vSItemType;
        VSItemType vSItemType2 = new VSItemType("VS_LIVE", 1);
        VS_LIVE = vSItemType2;
        VSItemType vSItemType3 = new VSItemType("FIRST_SHOW", 2);
        FIRST_SHOW = vSItemType3;
        VSItemType vSItemType4 = new VSItemType("REPLAY", 3);
        REPLAY = vSItemType4;
        VSItemType[] vSItemTypeArr = {vSItemType, vSItemType2, vSItemType3, vSItemType4};
        $VALUES = vSItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vSItemTypeArr);
    }

    public static VSItemType valueOf(String str) {
        return (VSItemType) Enum.valueOf(VSItemType.class, str);
    }

    public VSItemType(String str, int i) {
    }
}
