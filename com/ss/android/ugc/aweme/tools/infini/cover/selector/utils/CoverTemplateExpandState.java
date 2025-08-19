package com.ss.android.ugc.aweme.tools.infini.cover.selector.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class CoverTemplateExpandState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverTemplateExpandState[] $VALUES;
    public static final CoverTemplateExpandState COLLAPSE;
    public static final CoverTemplateExpandState DEFAULT;
    public static final CoverTemplateExpandState EXPAND;

    public static EnumEntries<CoverTemplateExpandState> getEntries() {
        return $ENTRIES;
    }

    public static CoverTemplateExpandState[] values() {
        return (CoverTemplateExpandState[]) $VALUES.clone();
    }

    static {
        CoverTemplateExpandState coverTemplateExpandState = new CoverTemplateExpandState("COLLAPSE", 0);
        COLLAPSE = coverTemplateExpandState;
        CoverTemplateExpandState coverTemplateExpandState2 = new CoverTemplateExpandState("EXPAND", 1);
        EXPAND = coverTemplateExpandState2;
        CoverTemplateExpandState coverTemplateExpandState3 = new CoverTemplateExpandState("DEFAULT", 2);
        DEFAULT = coverTemplateExpandState3;
        CoverTemplateExpandState[] coverTemplateExpandStateArr = {coverTemplateExpandState, coverTemplateExpandState2, coverTemplateExpandState3};
        $VALUES = coverTemplateExpandStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverTemplateExpandStateArr);
    }

    public static CoverTemplateExpandState valueOf(String str) {
        return (CoverTemplateExpandState) Enum.valueOf(CoverTemplateExpandState.class, str);
    }

    public CoverTemplateExpandState(String str, int i) {
    }
}
