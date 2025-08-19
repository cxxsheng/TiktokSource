package com.ss.android.ugc.aweme.search.vision.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageState[] $VALUES;
    public static final PageState DEFAULT;
    public static final PageState FRAME;
    public static final PageState FULL;

    public static EnumEntries<PageState> getEntries() {
        return $ENTRIES;
    }

    public static PageState[] values() {
        return (PageState[]) $VALUES.clone();
    }

    static {
        PageState pageState = new PageState("DEFAULT", 0);
        DEFAULT = pageState;
        PageState pageState2 = new PageState("FULL", 1);
        FULL = pageState2;
        PageState pageState3 = new PageState("FRAME", 2);
        FRAME = pageState3;
        PageState[] pageStateArr = {pageState, pageState2, pageState3};
        $VALUES = pageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStateArr);
    }

    public static PageState valueOf(String str) {
        return (PageState) Enum.valueOf(PageState.class, str);
    }

    public PageState(String str, int i) {
    }
}
