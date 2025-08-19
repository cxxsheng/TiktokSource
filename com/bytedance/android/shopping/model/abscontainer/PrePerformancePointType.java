package com.bytedance.android.shopping.model.abscontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PrePerformancePointType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrePerformancePointType[] $VALUES;
    public static final PrePerformancePointType CREATE_SCHEMA_END;
    public static final PrePerformancePointType CREATE_SCHEMA_START;
    public static final PrePerformancePointType PAGE_INIT;
    public static final PrePerformancePointType SKU_CHECK_END;
    public static final PrePerformancePointType SKU_CHECK_START;
    public final String value;

    public static EnumEntries<PrePerformancePointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PrePerformancePointType[] values() {
        return (PrePerformancePointType[]) $VALUES.clone();
    }

    static {
        PrePerformancePointType prePerformancePointType = new PrePerformancePointType("PAGE_INIT", 0, "C_PAGE_INIT");
        PAGE_INIT = prePerformancePointType;
        PrePerformancePointType prePerformancePointType2 = new PrePerformancePointType("SKU_CHECK_START", 1, "C_SKU_CHECK_START");
        SKU_CHECK_START = prePerformancePointType2;
        PrePerformancePointType prePerformancePointType3 = new PrePerformancePointType("SKU_CHECK_END", 2, "C_SKU_CHECK_END");
        SKU_CHECK_END = prePerformancePointType3;
        PrePerformancePointType prePerformancePointType4 = new PrePerformancePointType("CREATE_SCHEMA_START", 3, "C_SCHEMA_CREATE_START");
        CREATE_SCHEMA_START = prePerformancePointType4;
        PrePerformancePointType prePerformancePointType5 = new PrePerformancePointType("CREATE_SCHEMA_END", 4, "C_SCHEMA_CREATE_END");
        CREATE_SCHEMA_END = prePerformancePointType5;
        PrePerformancePointType[] prePerformancePointTypeArr = {prePerformancePointType, prePerformancePointType2, prePerformancePointType3, prePerformancePointType4, prePerformancePointType5};
        $VALUES = prePerformancePointTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prePerformancePointTypeArr);
    }

    public static PrePerformancePointType valueOf(String str) {
        return (PrePerformancePointType) Enum.valueOf(PrePerformancePointType.class, str);
    }

    public PrePerformancePointType(String str, int i, String str2) {
        this.value = str2;
    }
}
