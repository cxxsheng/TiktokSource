package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PageState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageState[] $VALUES;
    public static final PageState Empty;
    public static final PageState Error;
    public static final PageState Loading;
    public static final PageState Refresh;
    public static final PageState Success;

    public static EnumEntries<PageState> getEntries() {
        return $ENTRIES;
    }

    public static PageState[] values() {
        return (PageState[]) $VALUES.clone();
    }

    static {
        PageState pageState = new PageState("Loading", 0);
        Loading = pageState;
        PageState pageState2 = new PageState("Refresh", 1);
        Refresh = pageState2;
        PageState pageState3 = new PageState("Empty", 2);
        Empty = pageState3;
        PageState pageState4 = new PageState("Error", 3);
        Error = pageState4;
        PageState pageState5 = new PageState("Success", 4);
        Success = pageState5;
        PageState[] pageStateArr = {pageState, pageState2, pageState3, pageState4, pageState5};
        $VALUES = pageStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageStateArr);
    }

    public static PageState valueOf(String str) {
        return (PageState) Enum.valueOf(PageState.class, str);
    }

    public PageState(String str, int i) {
    }
}
