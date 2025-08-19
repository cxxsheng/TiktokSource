package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class FilterParamsNewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterParamsNewType[] $VALUES;
    public static final FilterParamsNewType ADJUSTMENT;
    public static final FilterParamsNewType COLOR;
    public static final FilterParamsNewType UNKNOWN;

    public static EnumEntries<FilterParamsNewType> getEntries() {
        return $ENTRIES;
    }

    public static FilterParamsNewType[] values() {
        return (FilterParamsNewType[]) $VALUES.clone();
    }

    static {
        FilterParamsNewType filterParamsNewType = new FilterParamsNewType("COLOR", 0);
        COLOR = filterParamsNewType;
        FilterParamsNewType filterParamsNewType2 = new FilterParamsNewType("ADJUSTMENT", 1);
        ADJUSTMENT = filterParamsNewType2;
        FilterParamsNewType filterParamsNewType3 = new FilterParamsNewType("UNKNOWN", 2);
        UNKNOWN = filterParamsNewType3;
        FilterParamsNewType[] filterParamsNewTypeArr = {filterParamsNewType, filterParamsNewType2, filterParamsNewType3};
        $VALUES = filterParamsNewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterParamsNewTypeArr);
    }

    public static FilterParamsNewType valueOf(String str) {
        return (FilterParamsNewType) Enum.valueOf(FilterParamsNewType.class, str);
    }

    public FilterParamsNewType(String str, int i) {
    }
}
