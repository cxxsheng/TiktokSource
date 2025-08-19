package com.ss.android.ugc.aweme.c2feed.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PanelColorMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelColorMode[] $VALUES;
    public static final PanelColorMode DARK;
    public static final PanelColorMode GRAY;
    public static final PanelColorMode LIGHT;

    public static EnumEntries<PanelColorMode> getEntries() {
        return $ENTRIES;
    }

    public static PanelColorMode[] values() {
        return (PanelColorMode[]) $VALUES.clone();
    }

    static {
        PanelColorMode panelColorMode = new PanelColorMode("GRAY", 0);
        GRAY = panelColorMode;
        PanelColorMode panelColorMode2 = new PanelColorMode("LIGHT", 1);
        LIGHT = panelColorMode2;
        PanelColorMode panelColorMode3 = new PanelColorMode("DARK", 2);
        DARK = panelColorMode3;
        PanelColorMode[] panelColorModeArr = {panelColorMode, panelColorMode2, panelColorMode3};
        $VALUES = panelColorModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelColorModeArr);
    }

    public static PanelColorMode valueOf(String str) {
        return (PanelColorMode) Enum.valueOf(PanelColorMode.class, str);
    }

    public PanelColorMode(String str, int i) {
    }
}
