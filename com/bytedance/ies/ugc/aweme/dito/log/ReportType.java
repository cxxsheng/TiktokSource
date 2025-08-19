package com.bytedance.ies.ugc.aweme.dito.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ReportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportType[] $VALUES;
    public static final ReportType IMMEDIATELY;
    public static final ReportType STATICS;
    public static final ReportType WARNING;

    public static EnumEntries<ReportType> getEntries() {
        return $ENTRIES;
    }

    public static ReportType[] values() {
        return (ReportType[]) $VALUES.clone();
    }

    static {
        ReportType reportType = new ReportType("WARNING", 0);
        WARNING = reportType;
        ReportType reportType2 = new ReportType("STATICS", 1);
        STATICS = reportType2;
        ReportType reportType3 = new ReportType("IMMEDIATELY", 2);
        IMMEDIATELY = reportType3;
        ReportType[] reportTypeArr = {reportType, reportType2, reportType3};
        $VALUES = reportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
    }

    public static ReportType valueOf(String str) {
        return (ReportType) Enum.valueOf(ReportType.class, str);
    }

    public ReportType(String str, int i) {
    }
}
