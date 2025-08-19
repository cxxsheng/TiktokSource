package com.ss.android.ugc.aweme.filter.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class FilterViewRateChangeEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterViewRateChangeEvent[] $VALUES;
    public static final FilterViewRateChangeEvent CHANGE_END;
    public static final FilterViewRateChangeEvent CHANGING;

    public static EnumEntries<FilterViewRateChangeEvent> getEntries() {
        return $ENTRIES;
    }

    public static FilterViewRateChangeEvent[] values() {
        return (FilterViewRateChangeEvent[]) $VALUES.clone();
    }

    static {
        FilterViewRateChangeEvent filterViewRateChangeEvent = new FilterViewRateChangeEvent("CHANGING", 0);
        CHANGING = filterViewRateChangeEvent;
        FilterViewRateChangeEvent filterViewRateChangeEvent2 = new FilterViewRateChangeEvent("CHANGE_END", 1);
        CHANGE_END = filterViewRateChangeEvent2;
        FilterViewRateChangeEvent[] filterViewRateChangeEventArr = {filterViewRateChangeEvent, filterViewRateChangeEvent2};
        $VALUES = filterViewRateChangeEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterViewRateChangeEventArr);
    }

    public static FilterViewRateChangeEvent valueOf(String str) {
        return (FilterViewRateChangeEvent) Enum.valueOf(FilterViewRateChangeEvent.class, str);
    }

    public FilterViewRateChangeEvent(String str, int i) {
    }
}
