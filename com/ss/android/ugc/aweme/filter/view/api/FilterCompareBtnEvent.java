package com.ss.android.ugc.aweme.filter.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FilterCompareBtnEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterCompareBtnEvent[] $VALUES;
    public static final FilterCompareBtnEvent TOUCHING;
    public static final FilterCompareBtnEvent TOUCHING_END;

    public static EnumEntries<FilterCompareBtnEvent> getEntries() {
        return $ENTRIES;
    }

    public static FilterCompareBtnEvent[] values() {
        return (FilterCompareBtnEvent[]) $VALUES.clone();
    }

    static {
        FilterCompareBtnEvent filterCompareBtnEvent = new FilterCompareBtnEvent("TOUCHING", 0);
        TOUCHING = filterCompareBtnEvent;
        FilterCompareBtnEvent filterCompareBtnEvent2 = new FilterCompareBtnEvent("TOUCHING_END", 1);
        TOUCHING_END = filterCompareBtnEvent2;
        FilterCompareBtnEvent[] filterCompareBtnEventArr = {filterCompareBtnEvent, filterCompareBtnEvent2};
        $VALUES = filterCompareBtnEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterCompareBtnEventArr);
    }

    public static FilterCompareBtnEvent valueOf(String str) {
        return (FilterCompareBtnEvent) Enum.valueOf(FilterCompareBtnEvent.class, str);
    }

    public FilterCompareBtnEvent(String str, int i) {
    }
}
