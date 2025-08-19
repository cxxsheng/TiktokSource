package com.bytedance.android.shopping.model.abscontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PerformancePointType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PerformancePointType[] $VALUES;
    public static final PerformancePointType CONTAINER_INIT_START;
    public static final PerformancePointType C_PAGE_START;
    public static final PerformancePointType FETCH_END;
    public static final PerformancePointType FETCH_START;
    public static final PerformancePointType INNER_START;
    public static final PerformancePointType INTERACTIVE;
    public static final PerformancePointType PARSE_SCHEMA_END;
    public static final PerformancePointType PARSE_SCHEMA_START;
    public static final PerformancePointType QUERY_PARAM_END;
    public static final PerformancePointType QUERY_PARAM_START;
    public static final PerformancePointType RENDER_END;
    public static final PerformancePointType RENDER_START;
    public static final PerformancePointType T_PAGE_START;
    public static final PerformancePointType YATA_RENDER_END;
    public static final PerformancePointType YATA_RENDER_START;
    public final String value;

    public static EnumEntries<PerformancePointType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PerformancePointType[] values() {
        return (PerformancePointType[]) $VALUES.clone();
    }

    static {
        PerformancePointType performancePointType = new PerformancePointType("C_PAGE_START", 0, "C_PAGE_START");
        C_PAGE_START = performancePointType;
        PerformancePointType performancePointType2 = new PerformancePointType("PARSE_SCHEMA_START", 1, "C_PARSE_SCHEMA_START");
        PARSE_SCHEMA_START = performancePointType2;
        PerformancePointType performancePointType3 = new PerformancePointType("PARSE_SCHEMA_END", 2, "C_PARSE_SCHEMA_END");
        PARSE_SCHEMA_END = performancePointType3;
        PerformancePointType performancePointType4 = new PerformancePointType("INNER_START", 3, "C_INNER_START");
        INNER_START = performancePointType4;
        PerformancePointType performancePointType5 = new PerformancePointType("QUERY_PARAM_START", 4, "C_QUERY_PARAM_START");
        QUERY_PARAM_START = performancePointType5;
        PerformancePointType performancePointType6 = new PerformancePointType("QUERY_PARAM_END", 5, "C_QUERY_PARAM_END");
        QUERY_PARAM_END = performancePointType6;
        PerformancePointType performancePointType7 = new PerformancePointType("FETCH_START", 6, "T_MAIN_FETCH_START");
        FETCH_START = performancePointType7;
        PerformancePointType performancePointType8 = new PerformancePointType("FETCH_END", 7, "T_MAIN_FETCH_END");
        FETCH_END = performancePointType8;
        PerformancePointType performancePointType9 = new PerformancePointType("CONTAINER_INIT_START", 8, "T_CONTAINER_INIT");
        CONTAINER_INIT_START = performancePointType9;
        PerformancePointType performancePointType10 = new PerformancePointType("T_PAGE_START", 9, "T_PAGE_START");
        T_PAGE_START = performancePointType10;
        PerformancePointType performancePointType11 = new PerformancePointType("RENDER_START", 10, "T_RENDER_START");
        RENDER_START = performancePointType11;
        PerformancePointType performancePointType12 = new PerformancePointType("RENDER_END", 11, "T_RENDER_END");
        RENDER_END = performancePointType12;
        PerformancePointType performancePointType13 = new PerformancePointType("INTERACTIVE", 12, "T_INTERACTIVE");
        INTERACTIVE = performancePointType13;
        PerformancePointType performancePointType14 = new PerformancePointType("YATA_RENDER_START", 13, "C_YATA_RENDER_START");
        YATA_RENDER_START = performancePointType14;
        PerformancePointType performancePointType15 = new PerformancePointType("YATA_RENDER_END", 14, "C_YATA_RENDER_END");
        YATA_RENDER_END = performancePointType15;
        PerformancePointType[] performancePointTypeArr = {performancePointType, performancePointType2, performancePointType3, performancePointType4, performancePointType5, performancePointType6, performancePointType7, performancePointType8, performancePointType9, performancePointType10, performancePointType11, performancePointType12, performancePointType13, performancePointType14, performancePointType15};
        $VALUES = performancePointTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(performancePointTypeArr);
    }

    public static PerformancePointType valueOf(String str) {
        return (PerformancePointType) Enum.valueOf(PerformancePointType.class, str);
    }

    public PerformancePointType(String str, int i, String str2) {
        this.value = str2;
    }
}
