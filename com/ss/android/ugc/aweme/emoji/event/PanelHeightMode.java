package com.ss.android.ugc.aweme.emoji.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PanelHeightMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelHeightMode[] $VALUES;
    public static final PanelHeightMode HIGHER;
    public static final PanelHeightMode NORMAL;
    public static final PanelHeightMode VARIABLE;

    public static EnumEntries<PanelHeightMode> getEntries() {
        return $ENTRIES;
    }

    public static PanelHeightMode[] values() {
        return (PanelHeightMode[]) $VALUES.clone();
    }

    static {
        PanelHeightMode panelHeightMode = new PanelHeightMode("NORMAL", 0);
        NORMAL = panelHeightMode;
        PanelHeightMode panelHeightMode2 = new PanelHeightMode("HIGHER", 1);
        HIGHER = panelHeightMode2;
        PanelHeightMode panelHeightMode3 = new PanelHeightMode("VARIABLE", 2);
        VARIABLE = panelHeightMode3;
        PanelHeightMode[] panelHeightModeArr = {panelHeightMode, panelHeightMode2, panelHeightMode3};
        $VALUES = panelHeightModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelHeightModeArr);
    }

    public static PanelHeightMode valueOf(String str) {
        return (PanelHeightMode) Enum.valueOf(PanelHeightMode.class, str);
    }

    public PanelHeightMode(String str, int i) {
    }
}
