package com.bytedance.android.shopping.commentv3.data;

import X.C0UHX;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportType[] $VALUES;
    public static final ReportType CLICK;
    public static final C0UHX Companion;
    public static final ReportType NORMAL;
    public static final ReportType SHOW;
    public final int type;

    public static EnumEntries<ReportType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ReportType[] values() {
        return (ReportType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UHX] */
    static {
        ReportType reportType = new ReportType("NORMAL", 0, 0);
        NORMAL = reportType;
        ReportType reportType2 = new ReportType("SHOW", 1, 1);
        SHOW = reportType2;
        ReportType reportType3 = new ReportType("CLICK", 2, 2);
        CLICK = reportType3;
        ReportType[] reportTypeArr = {reportType, reportType2, reportType3};
        $VALUES = reportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
        Companion = new Object() { // from class: X.0UHX
        };
    }

    public static ReportType valueOf(String str) {
        return (ReportType) Enum.valueOf(ReportType.class, str);
    }

    public ReportType(String str, int i, int i2) {
        this.type = i2;
    }
}
