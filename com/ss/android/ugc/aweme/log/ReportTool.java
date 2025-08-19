package com.ss.android.ugc.aweme.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ReportTool {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportTool[] $VALUES;
    public static final ReportTool APM_AGENT;
    public static final ReportTool APP_LOG;
    public static final ReportTool A_LOG;
    public static final ReportTool CUSTOM_EXCEPTION;
    public static final ReportTool LOCAL_TEST;

    public static EnumEntries<ReportTool> getEntries() {
        return $ENTRIES;
    }

    public static ReportTool[] values() {
        return (ReportTool[]) $VALUES.clone();
    }

    static {
        ReportTool reportTool = new ReportTool("A_LOG", 0);
        A_LOG = reportTool;
        ReportTool reportTool2 = new ReportTool("APP_LOG", 1);
        APP_LOG = reportTool2;
        ReportTool reportTool3 = new ReportTool("APM_AGENT", 2);
        APM_AGENT = reportTool3;
        ReportTool reportTool4 = new ReportTool("LOCAL_TEST", 3);
        LOCAL_TEST = reportTool4;
        ReportTool reportTool5 = new ReportTool("CUSTOM_EXCEPTION", 4);
        CUSTOM_EXCEPTION = reportTool5;
        ReportTool[] reportToolArr = {reportTool, reportTool2, reportTool3, reportTool4, reportTool5};
        $VALUES = reportToolArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportToolArr);
    }

    public static ReportTool valueOf(String str) {
        return (ReportTool) Enum.valueOf(ReportTool.class, str);
    }

    public ReportTool(String str, int i) {
    }
}
