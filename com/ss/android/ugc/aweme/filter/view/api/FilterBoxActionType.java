package com.ss.android.ugc.aweme.filter.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FilterBoxActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterBoxActionType[] $VALUES;
    public static final FilterBoxActionType BUILTIN_CLICK;
    public static final FilterBoxActionType INSERT;
    public static final FilterBoxActionType REMOVE;

    public static EnumEntries<FilterBoxActionType> getEntries() {
        return $ENTRIES;
    }

    public static FilterBoxActionType[] values() {
        return (FilterBoxActionType[]) $VALUES.clone();
    }

    static {
        FilterBoxActionType filterBoxActionType = new FilterBoxActionType("BUILTIN_CLICK", 0);
        BUILTIN_CLICK = filterBoxActionType;
        FilterBoxActionType filterBoxActionType2 = new FilterBoxActionType("INSERT", 1);
        INSERT = filterBoxActionType2;
        FilterBoxActionType filterBoxActionType3 = new FilterBoxActionType("REMOVE", 2);
        REMOVE = filterBoxActionType3;
        FilterBoxActionType[] filterBoxActionTypeArr = {filterBoxActionType, filterBoxActionType2, filterBoxActionType3};
        $VALUES = filterBoxActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterBoxActionTypeArr);
    }

    public static FilterBoxActionType valueOf(String str) {
        return (FilterBoxActionType) Enum.valueOf(FilterBoxActionType.class, str);
    }

    public FilterBoxActionType(String str, int i) {
    }
}
