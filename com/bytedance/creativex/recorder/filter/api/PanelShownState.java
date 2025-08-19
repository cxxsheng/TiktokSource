package com.bytedance.creativex.recorder.filter.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PanelShownState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelShownState[] $VALUES;
    public static final PanelShownState ON_DISMISSED;
    public static final PanelShownState ON_SHOWN;

    public static EnumEntries<PanelShownState> getEntries() {
        return $ENTRIES;
    }

    public static PanelShownState[] values() {
        return (PanelShownState[]) $VALUES.clone();
    }

    static {
        PanelShownState panelShownState = new PanelShownState("ON_SHOWN", 0);
        ON_SHOWN = panelShownState;
        PanelShownState panelShownState2 = new PanelShownState("ON_DISMISSED", 1);
        ON_DISMISSED = panelShownState2;
        PanelShownState[] panelShownStateArr = {panelShownState, panelShownState2};
        $VALUES = panelShownStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelShownStateArr);
    }

    public static PanelShownState valueOf(String str) {
        return (PanelShownState) Enum.valueOf(PanelShownState.class, str);
    }

    public PanelShownState(String str, int i) {
    }
}
