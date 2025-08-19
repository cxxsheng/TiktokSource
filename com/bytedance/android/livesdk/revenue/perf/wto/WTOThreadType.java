package com.bytedance.android.livesdk.revenue.perf.wto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class WTOThreadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOThreadType[] $VALUES;
    public static final WTOThreadType PeriodThread;
    public static final WTOThreadType UIThread;
    public static final WTOThreadType WorkerThread;
    public final String tag;

    public static EnumEntries<WTOThreadType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOThreadType[] values() {
        return (WTOThreadType[]) $VALUES.clone();
    }

    static {
        WTOThreadType wTOThreadType = new WTOThreadType("UIThread", 0, "UIThread");
        UIThread = wTOThreadType;
        WTOThreadType wTOThreadType2 = new WTOThreadType("PeriodThread", 1, "PeriodThread");
        PeriodThread = wTOThreadType2;
        WTOThreadType wTOThreadType3 = new WTOThreadType("WorkerThread", 2, "WorkThread");
        WorkerThread = wTOThreadType3;
        WTOThreadType[] wTOThreadTypeArr = {wTOThreadType, wTOThreadType2, wTOThreadType3};
        $VALUES = wTOThreadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOThreadTypeArr);
    }

    public static WTOThreadType valueOf(String str) {
        return (WTOThreadType) Enum.valueOf(WTOThreadType.class, str);
    }

    public WTOThreadType(String str, int i, String str2) {
        this.tag = str2;
    }
}
