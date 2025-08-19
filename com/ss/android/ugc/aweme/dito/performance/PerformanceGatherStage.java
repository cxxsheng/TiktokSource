package com.ss.android.ugc.aweme.dito.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PerformanceGatherStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PerformanceGatherStage[] $VALUES;
    public static final PerformanceGatherStage ENTIRE;
    public static final PerformanceGatherStage FMP;

    public static EnumEntries<PerformanceGatherStage> getEntries() {
        return $ENTRIES;
    }

    public static PerformanceGatherStage[] values() {
        return (PerformanceGatherStage[]) $VALUES.clone();
    }

    static {
        PerformanceGatherStage performanceGatherStage = new PerformanceGatherStage("FMP", 0);
        FMP = performanceGatherStage;
        PerformanceGatherStage performanceGatherStage2 = new PerformanceGatherStage("ENTIRE", 1);
        ENTIRE = performanceGatherStage2;
        PerformanceGatherStage[] performanceGatherStageArr = {performanceGatherStage, performanceGatherStage2};
        $VALUES = performanceGatherStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(performanceGatherStageArr);
    }

    public static PerformanceGatherStage valueOf(String str) {
        return (PerformanceGatherStage) Enum.valueOf(PerformanceGatherStage.class, str);
    }

    public PerformanceGatherStage(String str, int i) {
    }
}
