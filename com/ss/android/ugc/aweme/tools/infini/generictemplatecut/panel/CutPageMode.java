package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CutPageMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CutPageMode[] $VALUES;
    public static final CutPageMode ALBUM;
    public static final CutPageMode EDIT;

    public static EnumEntries<CutPageMode> getEntries() {
        return $ENTRIES;
    }

    public static CutPageMode[] values() {
        return (CutPageMode[]) $VALUES.clone();
    }

    static {
        CutPageMode cutPageMode = new CutPageMode("ALBUM", 0);
        ALBUM = cutPageMode;
        CutPageMode cutPageMode2 = new CutPageMode("EDIT", 1);
        EDIT = cutPageMode2;
        CutPageMode[] cutPageModeArr = {cutPageMode, cutPageMode2};
        $VALUES = cutPageModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cutPageModeArr);
    }

    public static CutPageMode valueOf(String str) {
        return (CutPageMode) Enum.valueOf(CutPageMode.class, str);
    }

    public CutPageMode(String str, int i) {
    }
}
