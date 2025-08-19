package com.ss.android.ugc.aweme.base.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SearchCardClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchCardClickArea[] $VALUES;
    public static final SearchCardClickArea CLICK_CONTAINER;
    public static final SearchCardClickArea CLICK_VIDEO_LAYOUT;

    public static EnumEntries<SearchCardClickArea> getEntries() {
        return $ENTRIES;
    }

    public static SearchCardClickArea[] values() {
        return (SearchCardClickArea[]) $VALUES.clone();
    }

    static {
        SearchCardClickArea searchCardClickArea = new SearchCardClickArea("CLICK_CONTAINER", 0);
        CLICK_CONTAINER = searchCardClickArea;
        SearchCardClickArea searchCardClickArea2 = new SearchCardClickArea("CLICK_VIDEO_LAYOUT", 1);
        CLICK_VIDEO_LAYOUT = searchCardClickArea2;
        SearchCardClickArea[] searchCardClickAreaArr = {searchCardClickArea, searchCardClickArea2};
        $VALUES = searchCardClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchCardClickAreaArr);
    }

    public static SearchCardClickArea valueOf(String str) {
        return (SearchCardClickArea) Enum.valueOf(SearchCardClickArea.class, str);
    }

    public SearchCardClickArea(String str, int i) {
    }
}
