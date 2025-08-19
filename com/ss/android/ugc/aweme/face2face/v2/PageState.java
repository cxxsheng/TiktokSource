package com.ss.android.ugc.aweme.face2face.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class PageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageState[] $VALUES;
    public static final PageState LOADING;
    public static final PageState LONG_TIME_LOADING;
    public static final PageState NO_PERMISSION;
    public static final PageState SUCCESS;

    public static EnumEntries<PageState> getEntries() {
        return $ENTRIES;
    }

    public static PageState[] values() {
        return (PageState[]) $VALUES.clone();
    }

    static {
        PageState pageState = new PageState("NO_PERMISSION", 0);
        NO_PERMISSION = pageState;
        PageState pageState2 = new PageState("LOADING", 1);
        LOADING = pageState2;
        PageState pageState3 = new PageState("LONG_TIME_LOADING", 2);
        LONG_TIME_LOADING = pageState3;
        PageState pageState4 = new PageState("SUCCESS", 3);
        SUCCESS = pageState4;
        PageState[] pageStateArr = {pageState, pageState2, pageState3, pageState4};
        $VALUES = pageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStateArr);
    }

    public static PageState valueOf(String str) {
        return (PageState) Enum.valueOf(PageState.class, str);
    }

    public PageState(String str, int i) {
    }
}
