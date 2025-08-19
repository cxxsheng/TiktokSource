package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PanelPerformanceStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelPerformanceStep[] $VALUES;
    public static final PanelPerformanceStep FRIENDS_DATA_ERROR;
    public static final PanelPerformanceStep LOAD_FRIENDS_DATA_FINISH;
    public static final PanelPerformanceStep LOAD_FRIENDS_DATA_START;
    public static final PanelPerformanceStep SORT_FRIENDS_DATA_FINISH;

    public static EnumEntries<PanelPerformanceStep> getEntries() {
        return $ENTRIES;
    }

    public static PanelPerformanceStep[] values() {
        return (PanelPerformanceStep[]) $VALUES.clone();
    }

    static {
        PanelPerformanceStep panelPerformanceStep = new PanelPerformanceStep("LOAD_FRIENDS_DATA_START", 0);
        LOAD_FRIENDS_DATA_START = panelPerformanceStep;
        PanelPerformanceStep panelPerformanceStep2 = new PanelPerformanceStep("LOAD_FRIENDS_DATA_FINISH", 1);
        LOAD_FRIENDS_DATA_FINISH = panelPerformanceStep2;
        PanelPerformanceStep panelPerformanceStep3 = new PanelPerformanceStep("SORT_FRIENDS_DATA_FINISH", 2);
        SORT_FRIENDS_DATA_FINISH = panelPerformanceStep3;
        PanelPerformanceStep panelPerformanceStep4 = new PanelPerformanceStep("FRIENDS_DATA_ERROR", 3);
        FRIENDS_DATA_ERROR = panelPerformanceStep4;
        PanelPerformanceStep[] panelPerformanceStepArr = {panelPerformanceStep, panelPerformanceStep2, panelPerformanceStep3, panelPerformanceStep4};
        $VALUES = panelPerformanceStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelPerformanceStepArr);
    }

    public static PanelPerformanceStep valueOf(String str) {
        return (PanelPerformanceStep) Enum.valueOf(PanelPerformanceStep.class, str);
    }

    public PanelPerformanceStep(String str, int i) {
    }
}
