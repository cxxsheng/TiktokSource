package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PanelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelStatus[] $VALUES;
    public static final PanelStatus CANCEL;
    public static final PanelStatus SAVE;
    public static final PanelStatus SHOW;

    public static EnumEntries<PanelStatus> getEntries() {
        return $ENTRIES;
    }

    public static PanelStatus[] values() {
        return (PanelStatus[]) $VALUES.clone();
    }

    static {
        PanelStatus panelStatus = new PanelStatus("SHOW", 0);
        SHOW = panelStatus;
        PanelStatus panelStatus2 = new PanelStatus("CANCEL", 1);
        CANCEL = panelStatus2;
        PanelStatus panelStatus3 = new PanelStatus("SAVE", 2);
        SAVE = panelStatus3;
        PanelStatus[] panelStatusArr = {panelStatus, panelStatus2, panelStatus3};
        $VALUES = panelStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelStatusArr);
    }

    public static PanelStatus valueOf(String str) {
        return (PanelStatus) Enum.valueOf(PanelStatus.class, str);
    }

    public PanelStatus(String str, int i) {
    }
}
