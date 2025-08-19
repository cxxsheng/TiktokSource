package com.ss.android.ugc.aweme.search.dynamic.base.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DynamicDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicDataType[] $VALUES;
    public static final DynamicDataType LYNX;
    public static final DynamicDataType WEB;

    public static EnumEntries<DynamicDataType> getEntries() {
        return $ENTRIES;
    }

    public static DynamicDataType[] values() {
        return (DynamicDataType[]) $VALUES.clone();
    }

    static {
        DynamicDataType dynamicDataType = new DynamicDataType("LYNX", 0);
        LYNX = dynamicDataType;
        DynamicDataType dynamicDataType2 = new DynamicDataType("WEB", 1);
        WEB = dynamicDataType2;
        DynamicDataType[] dynamicDataTypeArr = {dynamicDataType, dynamicDataType2};
        $VALUES = dynamicDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicDataTypeArr);
    }

    public static DynamicDataType valueOf(String str) {
        return (DynamicDataType) Enum.valueOf(DynamicDataType.class, str);
    }

    public DynamicDataType(String str, int i) {
    }
}
