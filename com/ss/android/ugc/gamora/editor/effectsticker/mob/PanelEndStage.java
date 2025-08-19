package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PanelEndStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelEndStage[] $VALUES;
    public static final PanelEndStage OTHERS;
    public static final PanelEndStage SUCCESS;
    public static final PanelEndStage WAIT_DEFAULT_LIST;
    public static final PanelEndStage WAIT_RECOMMEND_LIST;
    public final String value;

    public static EnumEntries<PanelEndStage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PanelEndStage[] values() {
        return (PanelEndStage[]) $VALUES.clone();
    }

    static {
        PanelEndStage panelEndStage = new PanelEndStage("SUCCESS", 0, "success");
        SUCCESS = panelEndStage;
        PanelEndStage panelEndStage2 = new PanelEndStage("WAIT_DEFAULT_LIST", 1, "stage_wait_default_list");
        WAIT_DEFAULT_LIST = panelEndStage2;
        PanelEndStage panelEndStage3 = new PanelEndStage("WAIT_RECOMMEND_LIST", 2, "stage_wait_recommend_list");
        WAIT_RECOMMEND_LIST = panelEndStage3;
        PanelEndStage panelEndStage4 = new PanelEndStage("OTHERS", 3, "stage_others");
        OTHERS = panelEndStage4;
        PanelEndStage[] panelEndStageArr = {panelEndStage, panelEndStage2, panelEndStage3, panelEndStage4};
        $VALUES = panelEndStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelEndStageArr);
    }

    public static PanelEndStage valueOf(String str) {
        return (PanelEndStage) Enum.valueOf(PanelEndStage.class, str);
    }

    public PanelEndStage(String str, int i, String str2) {
        this.value = str2;
    }
}
