package com.ss.android.ugc.aweme.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportType[] $VALUES;
    public static final ReportType ERROR;
    public static final ReportType NORMAL;

    public static EnumEntries<ReportType> getEntries() {
        return $ENTRIES;
    }

    public static ReportType[] values() {
        return (ReportType[]) $VALUES.clone();
    }

    static {
        ReportType reportType = new ReportType("NORMAL", 0);
        NORMAL = reportType;
        ReportType reportType2 = new ReportType("ERROR", 1);
        ERROR = reportType2;
        ReportType[] reportTypeArr = {reportType, reportType2};
        $VALUES = reportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
    }

    public static ReportType valueOf(String str) {
        return (ReportType) Enum.valueOf(ReportType.class, str);
    }

    public ReportType(String str, int i) {
    }
}
