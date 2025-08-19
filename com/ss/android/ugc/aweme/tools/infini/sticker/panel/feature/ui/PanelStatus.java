package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class PanelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelStatus[] $VALUES;
    public static final PanelStatus LOKI;
    public static final PanelStatus NETWORK_ERROR;
    public static final PanelStatus NORMAL;
    public static final PanelStatus SEARCH;

    public static EnumEntries<PanelStatus> getEntries() {
        return $ENTRIES;
    }

    public static PanelStatus[] values() {
        return (PanelStatus[]) $VALUES.clone();
    }

    static {
        PanelStatus panelStatus = new PanelStatus("NORMAL", 0);
        NORMAL = panelStatus;
        PanelStatus panelStatus2 = new PanelStatus("SEARCH", 1);
        SEARCH = panelStatus2;
        PanelStatus panelStatus3 = new PanelStatus("LOKI", 2);
        LOKI = panelStatus3;
        PanelStatus panelStatus4 = new PanelStatus("NETWORK_ERROR", 3);
        NETWORK_ERROR = panelStatus4;
        PanelStatus[] panelStatusArr = {panelStatus, panelStatus2, panelStatus3, panelStatus4};
        $VALUES = panelStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelStatusArr);
    }

    public static PanelStatus valueOf(String str) {
        return (PanelStatus) Enum.valueOf(PanelStatus.class, str);
    }

    public PanelStatus(String str, int i) {
    }
}
